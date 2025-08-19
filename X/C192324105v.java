package X;

import X.C106T;
import Y.ACListenerS1S1301000_38;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorIcon;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.InitType;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.105v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192324105v extends C106T<AnchorCell, C192322105t> {
    public final String d;
    public boolean e;

    public static String LJII(AnchorCell anchorCell) {
        boolean z;
        String extra = anchorCell.getExtra();
        if (extra == null) {
            extra = "";
        }
        if (extra.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return "";
        }
        try {
            String strOptString = new JSONObject(extra).optString("recommend_reason");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.an.bin.m.min140", "gmrec2rea3", "org/json/JSONException", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192324105v(C106W c106w, String fragmentType) {
        super(c106w);
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        this.d = fragmentType;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1dab, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C106T<AnchorCell, C192322105t>.c(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.105t
            public final SmartImageView e;
            public final DmtTextView f;
            public final DmtTextView g;
            public final DmtTextView h;
            public final /* synthetic */ C192324105v i;

            @Override // X.C106T.c
            public final void h2(AnchorCell cell) {
                String str;
                int i;
                ArrayList<String> arrayListLIZIZ;
                Intrinsics.checkNotNullParameter(cell, "cell");
                super.h2(cell);
                AnchorIcon anchorIconLIZ = cell.LIZ();
                int i2 = 0;
                if (anchorIconLIZ == null || (arrayListLIZIZ = anchorIconLIZ.LIZIZ()) == null || (str = arrayListLIZIZ.get(0)) == null) {
                    str = "";
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.into(this.e);
                lightenImageRequestBuilderLoad.display();
                this.f.setText(cell.LIZJ());
                this.g.setText(cell.LIZIZ());
                DmtTextView dmtTextView = this.h;
                this.i.getClass();
                if (!Intrinsics.areEqual(C192324105v.LJII(cell), "self_bind")) {
                    i2 = 8;
                }
                dmtTextView.setVisibility(i2);
                C106W c106w = this.i.b;
                if (c106w != null) {
                    i = c106w.i(cell);
                } else {
                    i = -1;
                }
                this.i.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS1S1301000_38(this, cell, this.i, i, C192324105v.LJII(cell), 4));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                this.i = this;
                this.e = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kz__res_0x7f0a4a8b);
                this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3pa_res_0x7f0ac0c5);
                this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3pb_res_0x7f0ac0c6);
                this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2iz_res_0x7f0ab973);
            }
        };
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, Object obj) {
        int i;
        C106T.c holder = (C106T.c) viewHolder;
        AnchorCell cell = (AnchorCell) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(cell, "cell");
        holder.h2(cell);
        C106W c106w = this.b;
        if (c106w != null) {
            i = c106w.i(cell);
        } else {
            i = -1;
        }
        String strLJII = LJII(cell);
        C19283410Pl c19283410Pl = C19283410Pl.LIZ;
        C106W c106w2 = this.b;
        String str = this.d;
        c19283410Pl.getClass();
        C19283410Pl.LJFF(cell, c106w2, str, i, strLJII, false);
        if (!this.e && BdpApiUtils.isMicroAppSchema(cell.LIZLLL())) {
            ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.0LRj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MiniAppServiceProxy.inst().getService().initMiniApp(InitType.MINI_APP, "anchor");
                }
            });
            this.e = true;
        }
    }
}
