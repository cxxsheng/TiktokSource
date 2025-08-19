package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.SettingLynxContainerFragment;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LinkNoScrollViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTM, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BTM extends C0C8D {
    public final Context a;
    public final DataCenter b;
    public final C1627510sLS c;
    public final ViewPager d;
    public C0BUS e;
    public final int f;
    public final boolean g;
    public final String h;
    public boolean i;
    public ViewGroup j;
    public final CompositeDisposable k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f1403m;
    public TextView n;
    public TextView o;
    public final C292700BSn p;

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0C8F
    public int getScene() {
        return LinkPanelUtilKt.LIZJ();
    }

    public final ViewGroup Jg() {
        ViewGroup viewGroup = this.j;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("topBarView");
        return null;
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.k.dispose();
    }

    public final void Lg() {
        IRoom value;
        if (C309360Bxj.LIZLLL()) {
            UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id.lmm));
            UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id.lmn));
            return;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIILIIL(this.c).getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (!C07NN.LIZJ(value).ch()) {
            if (this.g) {
                UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id.lmm));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id.lmm), new ACListenerS43S0100000_6(this, 167));
                C295180Bar.LJIIZILJ("show", this.d.getCurrentItem(), "", 0, 0, 0);
            } else {
                UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id.lmn));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id.lmn), new ACListenerS43S0100000_6(this, 168));
                C295180Bar.LJIIZILJ("show", this.d.getCurrentItem(), "", 0, 0, 0);
            }
        }
    }

    public final void uh() {
        boolean zBooleanValue;
        Boolean bool;
        Room currentRoom = C309360Bxj.LJIIJJI(this).getCurrentRoom();
        if (currentRoom != null) {
            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LIZLLL;
            Boolean bool2 = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id.xw9).setVisibility(8);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C295180Bar.LJJII(linkedHashMap);
            C295180Bar.LJJIIZI(C0BTH.LIZ(), linkedHashMap);
            C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_link_setting_click", linkedHashMap, IRoom.class);
            if (!LinkPanelUtilKt.LJIIJJI()) {
                if (C295700Bbh.LIZJ()) {
                    C0BUS c0bus = this.e;
                    if (c0bus != null) {
                        C0BSI c0bsi = SettingLynxContainerFragment.r;
                        Intrinsics.checkNotNull(c0bus);
                        DataCenter dataCenter = this.b;
                        C1627510sLS c1627510sLS = this.c;
                        int i = this.f;
                        c0bsi.getClass();
                        c0bus.goToFragment(C0BSI.LIZ(c0bus, dataCenter, currentRoom, c1627510sLS, null, i, true));
                        return;
                    }
                    return;
                }
                C0BUS c0bus2 = this.e;
                if (c0bus2 == null) {
                    return;
                }
                Intrinsics.checkNotNull(c0bus2);
                boolean z = this.g;
                DataCenter dataCenter2 = this.b;
                if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                c0bus2.goToFragment(C0BS5.LIZ(c0bus2, currentRoom, z, zBooleanValue, this.f, this.b, false, true));
                return;
            }
            if (C295700Bbh.LIZJ()) {
                C0BUS c0bus3 = this.e;
                if (c0bus3 == null) {
                    return;
                }
                C0BSI c0bsi2 = SettingLynxContainerFragment.r;
                Intrinsics.checkNotNull(c0bus3);
                DataCenter dataCenter3 = this.b;
                C1627510sLS c1627510sLS2 = this.c;
                c0bsi2.getClass();
                c0bus3.goToFragment(C0BSI.LIZ(c0bus3, dataCenter3, currentRoom, c1627510sLS2, null, -1, true));
                return;
            }
            C0BUS c0bus4 = this.e;
            if (c0bus4 == null) {
                return;
            }
            Intrinsics.checkNotNull(c0bus4);
            c0bus4.goToFragment(C292480BRr.LIZ(c0bus4, currentRoom, this.c, this.b, "link_setting_click"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Kg() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id.san).setVisibility(8);
        if (C310600Bzj.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab).setVisibility(8);
            return;
        }
        if (this.i) {
            if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isCurrentUserIsSinger()) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setCompoundDrawablesWithIntrinsicBounds(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086c91), (Drawable) null, (Drawable) null, (Drawable) null);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f11a2d1);
            } else {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setCompoundDrawablesWithIntrinsicBounds(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086c90), (Drawable) null, (Drawable) null, (Drawable) null);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f11a2cf);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setCompoundDrawablePadding(C1621630sBy.LIZJ(2.0f));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setTextSize(15.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 256)));
            return;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setCompoundDrawables(null, null, null, null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000"));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setTextSize(14.0f);
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null) {
            if (num.intValue() == 0) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f11b24b);
            } else if (num.intValue() == 1) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f119ad2);
            } else if (num.intValue() == 2) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f11a1f5);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(Jg(), R.id._78_res_0x7f0a05ab), new ACListenerS43S0100000_6(this, 166));
        C0C7H.LJIIJ().LJI(this.p);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th() {
        /*
            Method dump skipped, instructions count: 1618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BTM.th():void");
    }

    public final void Ig(TextView textView, TextView textView2) {
        View[] viewArr = new View[1];
        TextView textView3 = this.o;
        TextView textView4 = null;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animHolder");
            textView3 = null;
        }
        viewArr[0] = textView3;
        AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(viewArr);
        float[] fArr = new float[2];
        TextView textView5 = this.o;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animHolder");
        } else {
            textView4 = textView5;
        }
        fArr[0] = textView4.getWidth();
        fArr[1] = textView2.getWidth();
        animatorBuilderLIZ.LJFF(fArr);
        animatorBuilderLIZ.LIZ.interpolator(new PathInterpolator(0.5f, 0.0f, 0.5f, 1.0f));
        LiveAnimator liveAnimator = animatorBuilderLIZ.LIZ;
        liveAnimator.getClass();
        AnimatorBuilder animatorBuilder = new AnimatorBuilder(liveAnimator, textView2);
        ((ArrayList) liveAnimator.LIZ).add(animatorBuilder);
        animatorBuilder.LIZJ("alpha", 0.0f, 1.0f);
        LiveAnimator liveAnimator2 = animatorBuilder.LIZ;
        liveAnimator2.getClass();
        AnimatorBuilder animatorBuilder2 = new AnimatorBuilder(liveAnimator2, textView);
        ((ArrayList) liveAnimator2.LIZ).add(animatorBuilder2);
        animatorBuilder2.LIZJ("alpha", 1.0f, 0.0f);
        animatorBuilder2.LIZ.LIZIZ = 200L;
        animatorBuilder2.LJ();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0BSn] */
    public C0BTM(Context mContext, DataCenter dataCenter, C1627510sLS c1627510sLS, LinkNoScrollViewPager viewPager, C0BUS c0bus, int i, boolean z, String requestPage) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.a = mContext;
        this.b = dataCenter;
        this.c = c1627510sLS;
        this.d = viewPager;
        this.e = c0bus;
        this.f = i;
        this.g = z;
        this.h = requestPage;
        this.k = new CompositeDisposable();
        this.p = new InterfaceC1698806eF() { // from class: X.0BSn
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (!this.a.i && num != null) {
                    if (num.intValue() == 0) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.Jg(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f11b24b);
                    } else if (num.intValue() == 1) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.Jg(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f119ad2);
                    } else {
                        if (num.intValue() != 2) {
                            return;
                        }
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.Jg(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f11a1f5);
                    }
                }
            }
        };
    }
}
