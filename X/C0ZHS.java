package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.TabModuleFragmentGenerator;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.module.status.BuildStatusViewConfig;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZHS extends C901260ZHd implements C0ZHJ {
    public BuildStatusViewConfig g;

    @Override // X.C0ZHJ
    public final void LJ(boolean z) {
    }

    @Override // X.C0ZHJ
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.C0ZHJ
    public final void onDestroy() {
    }

    @Override // X.C0ZHJ
    public final void onPause() {
    }

    @Override // X.C0ZHJ
    public final void onResume() {
    }

    @Override // X.C0ZHJ
    public final void onStart() {
    }

    @Override // X.C0ZHJ
    public final void onStop() {
    }

    @Override // X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.C901310ZHi
    public final View LJIJJ() {
        final Context context = LJIILLIIL().LIZ;
        final BuildStatusViewConfig buildStatusViewConfig = this.g;
        return new C1186290gro(context, buildStatusViewConfig) { // from class: X.0grr
            public final BuildStatusViewConfig k;

            public final BuildStatusViewConfig getBuildStatusViewConfig() {
                return this.k;
            }

            @Override // X.C1186290gro
            public DmtDefaultStatus getStatus() {
                String string;
                String string2;
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(context2, R.drawable.__res_0x7f0840c0));
                BuildStatusViewConfig buildStatusViewConfig2 = this.k;
                if (buildStatusViewConfig2 == null || (string = buildStatusViewConfig2.getEmptyTitle()) == null) {
                    string = getContext().getString(R.string.__res_0x7f11b499);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                builder.LJFF(string);
                BuildStatusViewConfig buildStatusViewConfig3 = this.k;
                if (buildStatusViewConfig3 == null || (string2 = buildStatusViewConfig3.getEmptyDesc()) == null) {
                    string2 = getContext().getString(R.string.__res_0x7f11b49a);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                builder.LIZJ(string2);
                DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
                return dmtDefaultStatusBuild;
            }

            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
                    PlayerJatoHelper.onViewScroll();
                }
                return super.dispatchTouchEvent(motionEvent);
            }

            @Override // X.C1186290gro, android.widget.ScrollView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.ass2.mod.sta12.BuildSearchEmptyView", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_assembly_module_status_BuildSearchEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, -1, false);
                Intrinsics.checkNotNullParameter(context, "context");
                this.k = buildStatusViewConfig;
            }
        };
    }

    @Override // X.C0ZHJ
    public final void onDestroyView() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewParent parent = LJIJJLI().getParent();
        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, LJIJJLI());
        }
        DmtTextLoadingLayout dmtTextLoadingLayoutLJIILJJIL = LJIILJJIL();
        ViewParent parent2 = dmtTextLoadingLayoutLJIILJJIL.getParent();
        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, dmtTextLoadingLayoutLJIILJJIL);
        }
    }

    @Override // X.C901310ZHi
    public final void LJJ(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
    }

    @Override // X.C901310ZHi, X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        JsonObject jsonObjectLIZLLL;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C0ZHR c0zhr = (C0ZHR) this.d;
        BuildStatusViewConfig buildStatusViewConfig = null;
        if (c0zhr == null) {
            jsonObjectLIZLLL = null;
        } else {
            try {
                jsonObjectLIZLLL = c0zhr.LIZLLL();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.ass2.mod.sta12.bui10", "gbustavcon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Gson gsonLIZJ = TabModuleFragmentGenerator.LIZJ();
        if (jsonObjectLIZLLL != null) {
            jsonElement = jsonObjectLIZLLL.get("status_view");
        } else {
            jsonElement = null;
        }
        buildStatusViewConfig = (BuildStatusViewConfig) gsonLIZJ.fromJson(jsonElement, BuildStatusViewConfig.class);
        this.g = buildStatusViewConfig;
        super.LJIIJJI(moduleContext);
    }

    @Override // X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        C0ZF3 c0zf3;
        Intrinsics.checkNotNullParameter(view, "view");
        BuildStatusViewConfig buildStatusViewConfig = this.g;
        if (buildStatusViewConfig != null && buildStatusViewConfig.getLoadMoreStatusStyle() == 1 && (c0zf3 = LJIILLIIL().LJIILJJIL) != null) {
            c0zf3.LLZILL(new C1046703wM());
        }
        C1196770h8i<C0ZJ6<?>> c1196770h8i = LJIILLIIL().LJIIIIZZ;
        if (c1196770h8i != null) {
            LifecycleOwner viewLifecycleOwner = LJIILLIIL().LIZIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c1196770h8i.LIZ(viewLifecycleOwner, new AObjectS159S0100000_21(this, 384));
        }
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
