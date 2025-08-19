package X;

import android.app.Activity;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS34S0210000_2;
import kotlin.jvm.internal.ALambdaS57S0210000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tZN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1674580tZN extends AbstractC1022380cbR {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    public static DuxPopupNotice LJFF(final FragmentActivity activity, final C856600XcF wrapper, final boolean z) {
        long j;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.18Oj
        });
        ImageView imageView = new ImageView(activity);
        imageView.setImageTintList(ContextCompat.getColorStateList(activity, R.color.TextReverse));
        imageView.setImageResource(R.drawable.__res_0x7f082b29);
        builder.setLeftView(imageView);
        builder.setLeftTextAttrs(new ALambdaS57S0210000_33(z, activity, builder, 1));
        builder.setRightIconAttrs(new ALambdaS34S0210000_2(activity, builder, z, 2));
        builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0tTg
            @Override // X.InterfaceC2285111EPq
            public final void LIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZJ(DuxPopupNotice obj) {
                QLiveData<String> qLiveData;
                QLiveData<String> qLiveData2;
                Intrinsics.checkNotNullParameter(obj, "obj");
                wrapper.LIZIZ();
                AutoPlayViewModel autoPlayViewModelLIZ = C1093450eS4.LIZ(activity);
                if (z) {
                    if (autoPlayViewModelLIZ != null && (qLiveData2 = autoPlayViewModelLIZ.d) != null) {
                        qLiveData2.postValue("success");
                        return;
                    }
                    return;
                }
                if (autoPlayViewModelLIZ == null || (qLiveData = autoPlayViewModelLIZ.e) == null) {
                    return;
                }
                qLiveData.postValue("success");
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZLLL(DuxPopupNotice obj) {
                FragmentActivity fragmentActivity;
                Intrinsics.checkNotNullParameter(obj, "obj");
                wrapper.LJ();
                if (z) {
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                        final Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
                        Task.callInBackground(new Callable() { // from class: X.01xN
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                String aid;
                                String authorUid;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                Aweme aweme = awemeAl1;
                                if (aweme == null || (aid = aweme.getAid()) == null) {
                                    aid = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                                Aweme aweme2 = awemeAl1;
                                if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                                    authorUid = "";
                                }
                                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker$reportAutoPlayEnableToastShow$1", "call", "()V", "0");
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            }
        });
        builder.setUseButtonStyleAtEnd(true);
        builder.setOutsideTouchable(true);
        if (z) {
            j = Long.MAX_VALUE;
        } else {
            j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        builder.setDuration(j);
        return builder.build();
    }
}
