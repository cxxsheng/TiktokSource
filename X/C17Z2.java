package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.TopAssetMsgService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17Z2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Z2 extends BaseMVIView<C17ZH, Object> {
    public final Context LJII;
    public final View LJIIIIZZ;
    public final FrameLayout LJIIIZ;
    public C17MI LJIIJ;
    public String LJIIJJI;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        C17MI c17mi = this.LJIIJ;
        if (c17mi != null) {
            c17mi.dispose();
        }
        FrameLayout frameLayout = this.LJIIIZ;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        C17MI c17mi;
        C17NE<?> c17neM8;
        Intrinsics.checkNotNullParameter(e, "e");
        if ((e instanceof C17Z4) && (c17mi = this.LJIIJ) != null && (c17neM8 = c17mi.m8()) != null) {
            c17neM8.sendJsEvent("update_activity_avatars", ((C17Z4) e).LIZ);
            return false;
        }
        return false;
    }

    public C17Z2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJII = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d37d0, (ViewGroup) null);
        this.LJIIIIZZ = viewInflate;
        this.LJIIIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a5__res_0x7f0a0ba6);
        this.LJIIJJI = "";
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        C17NE<?> c17neM8;
        C17MI c17miBD;
        C17NE<?> c17neM82;
        C17NE<?> c17neM83;
        C17ZH state = (C17ZH) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        ReadOnlyProperty readOnlyProperty = state.LIZ;
        KProperty<?>[] kPropertyArr = C17ZH.LIZJ;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21118517ds) readOnlyProperty.getValue(state, kPropertyArr[0]);
        InterfaceC21117017dd interfaceC21117017dd2 = (InterfaceC21118517ds) state.LIZIZ.getValue(state, kPropertyArr[1]);
        Object objLIZ = c21111217ch.LIZJ.LIZ(interfaceC21117017dd);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd);
        } else {
            objLIZ = null;
        }
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd2);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd2);
        } else {
            objLIZ2 = null;
        }
        if (objLIZ == null) {
            if (objLIZ2 != null) {
                objLIZ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
            } else {
                return;
            }
        }
        if (objLIZ2 == null) {
            objLIZ2 = ((AbstractC21117617dj) interfaceC21117017dd2).LIZJ();
        }
        Map<String, ? extends Object> map = (Map) objLIZ2;
        String str = (String) objLIZ;
        if (!Intrinsics.areEqual(str, this.LJIIJJI)) {
            C17MI c17mi = this.LJIIJ;
            if (c17mi != null) {
                c17mi.dispose();
            }
            this.LJIIJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIIIZ);
            this.LJIIJJI = str;
            if (str.length() > 0) {
                ReadOnlyProperty readOnlyProperty2 = C0QCM.LIZIZ;
                KProperty<?>[] kPropertyArr2 = C0QCM.LIZ;
                if (((Boolean) readOnlyProperty2.getValue(null, kPropertyArr2[0])).booleanValue()) {
                    c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(this.LJII, Uri.parse(str), null);
                } else {
                    c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, Uri.parse(str), null);
                }
                this.LJIIJ = c17miBD;
                if (c17miBD != null) {
                    if (((Boolean) C0QCM.LIZJ.getValue(null, kPropertyArr2[1])).booleanValue()) {
                        try {
                            c17miBD.yB0();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.atm.AtmosphereMVIView", "tryLoadSoLib", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("TopEffect", "registerKryptonServices error " + e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    FrameLayout frameLayout = this.LJIIIZ;
                    if (frameLayout != null) {
                        frameLayout.addView(c17miBD.Md());
                    }
                }
                C17MI c17mi2 = this.LJIIJ;
                if (c17mi2 != null && (c17neM83 = c17mi2.m8()) != null) {
                    c17neM83.load(null, map);
                }
                C17MI c17mi3 = this.LJIIJ;
                if (c17mi3 != null && (c17neM82 = c17mi3.m8()) != null) {
                    c17neM82.registerMethod("activity_float_asset_lynx_page_event", new BaseStatefulMethod.Provider() { // from class: X.17Z3
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new BaseStatefulMethod<C21104817bf, Object>() { // from class: X.17be
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                public final void onTerminate() {
                                }

                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                public final void invoke(C21104817bf c21104817bf, CallContext context) {
                                    Object objLJFF;
                                    C21104817bf params = c21104817bf;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                                    if (giftScopeLIZIZ != null) {
                                        ScopeManager.LIZ.getClass();
                                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, TopAssetMsgService.class);
                                    } else {
                                        objLJFF = null;
                                    }
                                    TopAssetMsgService topAssetMsgService = (TopAssetMsgService) objLJFF;
                                    if (topAssetMsgService != null) {
                                        topAssetMsgService.LIZIZ(params.LIZLLL(), params.LIZ(), params.LIZIZ(), params.LIZJ());
                                    }
                                }
                            };
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        String json = GsonProtectorUtils.toJson(C0E5W.LIZJ, map);
        json.toString();
        C17MI c17mi4 = this.LJIIJ;
        if (c17mi4 != null && (c17neM8 = c17mi4.m8()) != null) {
            c17neM8.sendJsEvent("update_activity_information", json);
        }
    }
}
