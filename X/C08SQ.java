package X;

import Y.ACListenerS42S0100000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenAnchorInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.08SQ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08SQ extends AbstractC1309630k4k {
    public View j;
    public RemoteImageView k;
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f1285m;
    public DmtTextView n;

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJJI() {
        if (this.i) {
            LJIILIIL("teen_anchor_entrance_show");
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIL() {
        this.i = true;
        LJIILIIL("teen_anchor_entrance_show");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08SQ(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) throws Throwable {
        ViewGroup viewGroup;
        RemoteImageView remoteImageView;
        DmtTextView dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView2 = null;
        if ((view instanceof LinearLayout) && (viewGroup = (ViewGroup) view) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d362d, viewGroup, true);
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ame);
            } else {
                remoteImageView = null;
            }
            this.k = remoteImageView;
            View view2 = this.j;
            if (view2 != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z6__res_0x7f0aaa51);
            } else {
                dmtTextView = null;
            }
            this.l = dmtTextView;
            View view3 = this.j;
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.al9);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.f1285m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view4 = this.j;
            if (view4 != null) {
                dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.al8);
            }
            this.n = dmtTextView2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 543));
        }
    }

    public final void LJIILIIL(String str) {
        TeenAnchorInfo teenAnchorInfo;
        String aid;
        Aweme aweme = this.d;
        if (aweme != null && (teenAnchorInfo = aweme.getTeenAnchorInfo()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("event_page", this.f);
            eventMapBuilderNewBuilder.appendParam("enter_from", this.f);
            eventMapBuilderNewBuilder.appendParam("anchor_type", teenAnchorInfo.getType());
            eventMapBuilderNewBuilder.appendParam("anchor_id", teenAnchorInfo.getId());
            Aweme aweme2 = this.d;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Intrinsics.checkNotNull(mapBuilder);
            c1298460jmj.onEvent(str, mapBuilder);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        TeenAnchorInfo teenAnchorInfo;
        String id;
        String open_url;
        String titleTag;
        Aweme aweme;
        super.LJII(c1309640k4l);
        if (c1309640k4l != null && (aweme = c1309640k4l.LIZ) != null) {
            teenAnchorInfo = aweme.getTeenAnchorInfo();
        } else {
            teenAnchorInfo = null;
        }
        if (teenAnchorInfo != null && (id = teenAnchorInfo.getId()) != null && id.length() != 0 && (open_url = teenAnchorInfo.getOpen_url()) != null && open_url.length() != 0 && (titleTag = teenAnchorInfo.getTitleTag()) != null && titleTag.length() != 0 && teenAnchorInfo.getIcon() != null) {
            View view = this.j;
            if (view != null) {
                view.setVisibility(0);
            }
            FrescoHelper.LJIIJJI(teenAnchorInfo.getIcon(), this.k);
            DmtTextView dmtTextView = this.l;
            if (dmtTextView != null) {
                dmtTextView.setText(teenAnchorInfo.getTitleTag());
            }
            String title = teenAnchorInfo.getTitle();
            if (title != null && !StringsKt__StringsKt.isBlank(title)) {
                View view2 = this.f1285m;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                DmtTextView dmtTextView2 = this.n;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(0);
                }
                DmtTextView dmtTextView3 = this.n;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(teenAnchorInfo.getTitle());
                    return;
                }
                return;
            }
            View view3 = this.f1285m;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            DmtTextView dmtTextView4 = this.n;
            if (dmtTextView4 == null) {
                return;
            }
            dmtTextView4.setVisibility(8);
            return;
        }
        View view4 = this.j;
        if (view4 == null) {
            return;
        }
        view4.setVisibility(8);
    }
}
