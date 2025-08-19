package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import com.ss.android.ugc.aweme.bizmodule.diamond.c2.NearbyC2Diamond;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bgP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987020bgP implements InterfaceC992870bpq {
    public final /* synthetic */ NearbyC2Diamond LIZ;

    @Override // X.InterfaceC992870bpq
    public final String getName() {
        return "calculateLynxCardFrame";
    }

    public C987020bgP(NearbyC2Diamond nearbyC2Diamond) {
        this.LIZ = nearbyC2Diamond;
    }

    @Override // X.InterfaceC992870bpq
    public void onEvent(InterfaceC978770bT6 event) {
        View viewHh0;
        final BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(event, "event");
        Object params = event.getParams();
        Object objCreateFailure = null;
        if (!(params instanceof JSONObject)) {
            params = null;
        }
        JSONObject jSONObject = (JSONObject) params;
        if (jSONObject != null) {
            final NearbyC2Diamond nearbyC2Diamond = this.LIZ;
            final int iOptInt = jSONObject.optInt("card_type");
            int iOptInt2 = jSONObject.optInt("page_type");
            final int iLJI = C979750bUg.LJI(nearbyC2Diamond.a.getPageType());
            if (iLJI != iOptInt2) {
                return;
            }
            SharkContainerView sharkContainerView = nearbyC2Diamond.T;
            if (sharkContainerView != null) {
                viewHh0 = sharkContainerView.Hh0(iOptInt);
            } else {
                viewHh0 = null;
            }
            if (viewHh0 instanceof BulletContainerView) {
                bulletContainerView = (BulletContainerView) viewHh0;
            } else {
                bulletContainerView = null;
            }
            try {
                int[] iArr = new int[2];
                if (bulletContainerView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(bulletContainerView, iArr);
                }
                final int i = iArr[0];
                final int i2 = iArr[1];
                SharkContainerView sharkContainerView2 = nearbyC2Diamond.T;
                if (sharkContainerView2 != null) {
                    sharkContainerView2.LJIIIZ(new InterfaceC978770bT6(iOptInt, iLJI, i2, i, bulletContainerView, nearbyC2Diamond) { // from class: X.0bgO
                        public final Object LIZ;

                        @Override // X.InterfaceC978770bT6
                        public final String getName() {
                            return "sendLynxCardFrame";
                        }

                        @Override // X.InterfaceC978770bT6
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            Number numberLIZ;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("card_type", iOptInt);
                            jSONObject2.put("page_type", iLJI);
                            jSONObject2.put("top", C987020bgP.LIZ(Integer.valueOf(i2), nearbyC2Diamond).intValue());
                            jSONObject2.put("left", C987020bgP.LIZ(Integer.valueOf(i), nearbyC2Diamond).intValue());
                            if (bulletContainerView != null) {
                                numberLIZ = C987020bgP.LIZ(Integer.valueOf(bulletContainerView.getWidth()), nearbyC2Diamond);
                            } else {
                                numberLIZ = null;
                            }
                            jSONObject2.put("width", numberLIZ);
                            jSONObject2.put("height", bulletContainerView != null ? C987020bgP.LIZ(Integer.valueOf(bulletContainerView.getHeight()), nearbyC2Diamond) : null);
                            this.LIZ = jSONObject2;
                        }
                    });
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.dia.c2.NearbyC2Diamond$getCalculateLynxCardFrameSubscriber$1", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public static final <T extends Number> T LIZ(T t2, NearbyC2Diamond nearbyC2Diamond) {
        return Integer.valueOf(UIUtils.px2dip(nearbyC2Diamond.a.getFragment().getContext(), t2.floatValue()));
    }
}
