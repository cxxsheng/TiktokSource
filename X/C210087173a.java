package X;

import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.173a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210087173a extends AnonymousClass1754<Object> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4348m = 0;
    public IBattlePrecisionMatch h;
    public C173Z j;
    public Map<Integer, View> f = new LinkedHashMap();
    public String g = "";
    public final long k = 1;
    public final ViewOnClickListenerC1274604s1 l = new ViewOnClickListenerC1274604s1(new AObjectS332S0100000_43(this, 61), 500);

    @Override // X.AnonymousClass1754
    public final float wV() {
        return 154.0f;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        EV("3");
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4134, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        String string;
        Context context = getContext();
        if (context == null || (string = context.getString(R.string.__res_0x7f119bfc)) == null) {
            return "";
        }
        return string;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void EV(String str) {
        String strLIZ;
        IRoom room;
        IBaseUser owner;
        HashMap map = new HashMap();
        IBattlePrecisionMatch iBattlePrecisionMatch = this.h;
        if (iBattlePrecisionMatch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("battlePrecisionMatch");
            iBattlePrecisionMatch = null;
        }
        Iterator<IBattlePrecisionMatcher> it = iBattlePrecisionMatch.getMatcherList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IBattlePrecisionMatcher next = it.next();
            String userId = next.getUserId();
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null && (owner = room.getOwner()) != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            } else {
                strLIZ = null;
            }
            if (!Intrinsics.areEqual(userId, strLIZ)) {
                String userId2 = next.getUserId();
                if (userId2 == null) {
                    userId2 = "";
                }
                map.put("inviter_id", userId2);
            }
        }
        IBattlePrecisionMatch iBattlePrecisionMatch2 = this.h;
        if (iBattlePrecisionMatch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("battlePrecisionMatch");
            iBattlePrecisionMatch2 = null;
        }
        String activityId = iBattlePrecisionMatch2.getActivityId();
        if (activityId != null && activityId.length() > 0) {
            map.put("invitee_list", "flex_activity");
            map.put("flex_activity_id", activityId);
            map.put("activity_id", activityId);
            map.put("panel_select", str);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_disturb_settings_panel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        String strLIZ;
        IRoom room;
        IBaseUser owner;
        String strLIZ2;
        IRoom room2;
        IBaseUser owner2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xwt), this.l);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xwo), this.l);
        String str2 = this.g;
        if (str2 != null && str2.length() > 0) {
            ((TextView) _$_findCachedViewById(R.id.xwt)).setText(str2);
        }
        HashMap map = new HashMap();
        IBattlePrecisionMatch iBattlePrecisionMatch = this.h;
        if (iBattlePrecisionMatch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("battlePrecisionMatch");
            iBattlePrecisionMatch = null;
        }
        Iterator<IBattlePrecisionMatcher> it = iBattlePrecisionMatch.getMatcherList().iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            IBattlePrecisionMatcher next = it.next();
            String userId = next.getUserId();
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (room2 = interfaceC1642330sjM.k6()) != null && (owner2 = room2.getOwner()) != null) {
                strLIZ2 = C1639270seQ.LIZ(owner2);
            } else {
                strLIZ2 = null;
            }
            if (!Intrinsics.areEqual(userId, strLIZ2)) {
                String userId2 = next.getUserId();
                if (userId2 == null) {
                    userId2 = "";
                }
                map.put("inviter_id", userId2);
            }
        }
        IBattlePrecisionMatch iBattlePrecisionMatch2 = this.h;
        if (iBattlePrecisionMatch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("battlePrecisionMatch");
            iBattlePrecisionMatch2 = null;
        }
        String activityId = iBattlePrecisionMatch2.getActivityId();
        if (activityId != null && activityId.length() > 0) {
            map.put("invitee_list", "flex_activity");
            map.put("flex_activity_id", activityId);
            map.put("activity_id", activityId);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_disturb_settings_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            HashMap map2 = new HashMap();
            IBattlePrecisionMatch iBattlePrecisionMatch3 = this.h;
            if (iBattlePrecisionMatch3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("battlePrecisionMatch");
                iBattlePrecisionMatch3 = null;
            }
            Iterator<IBattlePrecisionMatcher> it2 = iBattlePrecisionMatch3.getMatcherList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                IBattlePrecisionMatcher next2 = it2.next();
                String userId3 = next2.getUserId();
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                if (interfaceC1642330sjM2 != null && (room = interfaceC1642330sjM2.k6()) != null && (owner = room.getOwner()) != null) {
                    strLIZ = C1639270seQ.LIZ(owner);
                } else {
                    strLIZ = null;
                }
                if (!Intrinsics.areEqual(userId3, strLIZ)) {
                    String userId4 = next2.getUserId();
                    if (userId4 != null) {
                        str = userId4;
                    }
                    map2.put("inviter_id", str);
                }
            }
            IBattlePrecisionMatch iBattlePrecisionMatch4 = this.h;
            if (iBattlePrecisionMatch4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("battlePrecisionMatch");
                iBattlePrecisionMatch4 = null;
            }
            String activityId2 = iBattlePrecisionMatch4.getActivityId();
            if (activityId2 != null && activityId2.length() > 0) {
                map2.put("invitee_list", "flex_activity");
                map2.put("flex_activity_id", activityId2);
                map2.put("activity_id", activityId2);
            }
            C1148580fsz c1148580fsz2 = new C1148580fsz();
            new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map2);
            C20936016pX c20936016pX2 = new C20936016pX();
            c20936016pX2.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            c20936016pX2.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz2.LIZIZ).addAll(c20936016pX2.LIZ);
            RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
            if (objLJFF2 != null) {
                ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_pk_disturb_settings_panel_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c6e, viewGroup, false);
    }
}
