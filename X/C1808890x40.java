package X;

import Y.ACListenerS6S0300000_4;
import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback;
import com.bytedance.bdp.appbase.base.event.BdpAppEventHelper;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.EProjectViewService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.business.rank.RankListAdapter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0x40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808890x40 extends C08O0 {
    public final TextView a;
    public final Button b;
    public final TextView c;
    public final ImageView d;
    public final ImageView e;
    public final TextView f;
    public final /* synthetic */ RankListAdapter g;

    public final void i2(String str) {
        JSONObject extra = new JSONObject().put("launch_from", "game_ranklist");
        SchemaInfo schemeInfo = this.g.a.getAppInfo().getSchemeInfo();
        MetaInfo metaInfo = this.g.a.getAppInfo().getMetaInfo();
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        BdpAppEventHelper.combineCommonParamsToJson(schemeInfo, metaInfo, extra);
        Activity currentActivity = this.g.a.getCurrentActivity();
        if (currentActivity != null) {
            final RankListAdapter rankListAdapter = this.g;
            AwemeService awemeService = (AwemeService) rankListAdapter.a.getService(AwemeService.class);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(extra);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "extra.toString()");
            awemeService.openCardProfilePanel(currentActivity, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new OnProfileCardOpenCallback() { // from class: X.0x41
                @Override // com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback
                public final void onClose() {
                    ((EProjectViewService) rankListAdapter.a.getService(EProjectViewService.class)).onProfileCardClose("");
                }

                @Override // com.byted.mgl.merge.service.api.aweme.OnProfileCardOpenCallback
                public final void onShow() {
                    ((EProjectViewService) rankListAdapter.a.getService(EProjectViewService.class)).onProfileCardOpen("");
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1808890x40(RankListAdapter rankListAdapter, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.g = rankListAdapter;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vdt);
        this.b = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vdr);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vdz);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qwe);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vdy);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vdw);
    }

    @Override // X.C08O0
    public final void h2(C1808910x42 c1808910x42, int i) {
        if (c1808910x42 != null) {
            RankListAdapter rankListAdapter = this.g;
            TextView textView = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1808910x42.LIZLLL());
            sb.append(rankListAdapter.c.LIZJ);
            textView.setText(StringBuilderCache.release(sb));
            this.f.setText(c1808910x42.LIZ());
            this.b.setText("查看");
            if (i < 3) {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            this.d.setImageDrawable(ResUtils.getDrawable(rankListAdapter.a.getApplicationContext(), R.drawable.__res_0x7f0845ef));
                        }
                    } else {
                        this.d.setImageDrawable(ResUtils.getDrawable(rankListAdapter.a.getApplicationContext(), R.drawable.__res_0x7f0845ee));
                    }
                } else {
                    this.d.setImageDrawable(ResUtils.getDrawable(rankListAdapter.a.getApplicationContext(), R.drawable.__res_0x7f0845ed));
                }
                this.c.setVisibility(4);
                this.d.setVisibility(0);
            } else {
                this.c.setText(String.valueOf(i + 1));
                this.d.setVisibility(4);
                this.c.setVisibility(0);
            }
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(c1808910x42.LIZJ(), this.e);
            rankListAdapter.a.getApplicationContext();
            bdpLoadImageOptions.angle(C496360JRv.LIZIZ(180.0f));
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(rankListAdapter.a.getApplicationContext(), bdpLoadImageOptions);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS6S0300000_4(rankListAdapter, this, c1808910x42, 14));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS6S0300000_4(rankListAdapter, this, c1808910x42, 15));
        }
    }
}
