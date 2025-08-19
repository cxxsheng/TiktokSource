package X;

import Y.ACListenerS41S0100000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.templateui.banner.SideBarBannerViewHolder$delayPlayDone$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0LTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547760LTn extends AbstractC547750LTm {
    public static final C551090Lce i = new InterfaceC551080Lcd() { // from class: X.0Lce
        @Override // X.InterfaceC551080Lcd
        public final C547760LTn newInstance(ViewGroup parent) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d159e, parent, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -1));
            C849930XFs.LIZ.LJI(C849930XFs.LJIIIZ().LIZJ().LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_close));
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
            return new C547760LTn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    };
    public View f;
    public C0XHH g;
    public View h;

    @Override // X.AbstractC547750LTm
    public final void onDetach() {
        super.onDetach();
        clear();
    }

    @Override // X.AbstractC547750LTm
    public final void onUnSelect() {
        super.onUnSelect();
        C0XHH c0xhh = this.g;
        if (c0xhh != null) {
            c0xhh.LJ();
        }
    }

    public final void clear() {
        View view = this.f;
        if (view != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
        View view2 = this.h;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, null);
        }
        View view3 = this.h;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        this.a = false;
        this.g = null;
        this.f = null;
        this.h = null;
        this.itemView.setVisibility(8);
    }

    @Override // X.AbstractC547750LTm
    public final void onSelect() {
        long autoSwitchIntervalMs;
        super.onSelect();
        C0XHH c0xhh = this.g;
        if (c0xhh != null) {
            c0xhh.LIZIZ();
            InterfaceC547740LTl interfaceC547740LTl = this.b;
            if (interfaceC547740LTl != null) {
                autoSwitchIntervalMs = interfaceC547740LTl.getAutoSwitchIntervalMs();
            } else {
                autoSwitchIntervalMs = 5000;
            }
            CoroutineScope coroutineScope = this.d;
            if (coroutineScope == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectScope");
                coroutineScope = null;
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SideBarBannerViewHolder$delayPlayDone$1(autoSwitchIntervalMs, this, null), 3, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C547760LTn(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.AbstractC547750LTm
    public final void onBind(BannerData data) {
        C547770LTo c547770LTo;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        if ((data instanceof C547770LTo) && (c547770LTo = (C547770LTo) data) != null) {
            if (c547770LTo.c) {
                clear();
                return;
            }
            this.itemView.setVisibility(0);
            C0XHH c0xhh = c547770LTo.a;
            this.g = c0xhh;
            this.f = c0xhh.getRealView();
            this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_close);
            View realView = c547770LTo.a.getRealView();
            if (realView != null) {
                ViewExtensionsKt.LJIIIZ(realView);
                View view = this.itemView;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    viewGroup.addView(realView);
                }
            }
            if (c547770LTo.d) {
                View view2 = this.h;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = this.h;
                if (view3 != null) {
                    view3.bringToFront();
                }
                View view4 = this.h;
                if (view4 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS41S0100000_3(c547770LTo, 410));
                return;
            }
            View view5 = this.h;
            if (view5 == null) {
                return;
            }
            view5.setVisibility(8);
        }
    }
}
