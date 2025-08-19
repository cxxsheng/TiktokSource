package X;

import X.C0MC6;
import X.C0MC7;
import Y.AConsumerS100S0100000_13;
import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.api.FavoritesFolderApi;
import com.ss.android.ugc.aweme.favorites.event.FavoriteFollowedFolderRefreshEvent;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S1400000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0MC6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MC6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Context context, FavoritesFolderInfo favoritesFolderInfo, TextView textView, String enterFrom, boolean z) {
        Integer followStatus;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(enterFrom, "folderDetail")) {
            return;
        }
        if (favoritesFolderInfo != null) {
            followStatus = favoritesFolderInfo.getFollowStatus();
        } else {
            followStatus = null;
        }
        if (z) {
            if (followStatus != null && followStatus.intValue() == 1) {
                followStatus = 2;
            } else {
                followStatus = 1;
            }
        }
        if (textView != null) {
            if (followStatus != null && followStatus.intValue() == 1) {
                if (Intrinsics.areEqual(enterFrom, "OtherHomePage")) {
                    textView.setText(ResUtilKt.getString(R.string.__res_0x7f117ba1));
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
                    textView.setBackgroundResource(R.drawable.__res_0x7f084eb2);
                    return;
                } else if (Intrinsics.areEqual(enterFrom, "folderDetail")) {
                    textView.setText(ResUtilKt.getString(R.string.__res_0x7f117ba1));
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
                    textView.setBackgroundResource(R.drawable.__res_0x7f084eb0);
                    return;
                } else {
                    textView.setText(ResUtilKt.getString(R.string.__res_0x7f117ba1));
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
                    textView.setBackgroundResource(R.drawable.__res_0x7f084eb1);
                    return;
                }
            }
            if (Intrinsics.areEqual(enterFrom, "folderDetail")) {
                textView.setText(ResUtilKt.getString(R.string.__res_0x7f117ba2));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                textView.setBackgroundResource(R.drawable.__res_0x7f084ead);
            } else {
                textView.setText(ResUtilKt.getString(R.string.__res_0x7f117ba2));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                textView.setBackgroundResource(R.drawable.__res_0x7f084eae);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Integer] */
    public static void LIZ(final Context context, final FavoritesFolderInfo favoritesFolderInfo, final TextView textView, final String enterFrom, final Function0 function0, final Function0 function02) {
        String secUid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (favoritesFolderInfo != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Integer followStatus = favoritesFolderInfo.getFollowStatus();
            if (followStatus != null && followStatus.intValue() == 1) {
                objectRef.element = 1;
                LIZJ(context, favoritesFolderInfo, textView, enterFrom, true);
            } else {
                objectRef.element = 2;
                LIZJ(context, favoritesFolderInfo, textView, enterFrom, true);
            }
            int iIntValue = ((Number) objectRef.element).intValue();
            Long id = favoritesFolderInfo.getId();
            Long lValueOf = Long.valueOf(favoritesFolderInfo.getUserId());
            User userInfo = favoritesFolderInfo.getUserInfo();
            if (userInfo != null) {
                secUid = userInfo.getSecUid();
            } else {
                secUid = null;
            }
            Observable<C0MC7> observableObserveOn = FavoritesFolderApi.LIZIZ().getFollowedFavoritesFolderStates(iIntValue, id, lValueOf, secUid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            observableObserveOn.subscribe(new AConsumerS100S0100000_13((Function1) new Function1<C0MC7, Unit>() { // from class: com.ss.android.ugc.aweme.favorites.utils.FollowedFolderUtils$changeFollowStateRequest$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C0MC7 c0mc7) {
                    int i;
                    long jLongValue;
                    int iIntValue2;
                    C0MC7 c0mc72 = c0mc7;
                    Integer numLIZ = c0mc72.LIZ();
                    if (numLIZ != null && numLIZ.intValue() == 3002281) {
                        Context context2 = context;
                        String strLIZIZ = c0mc72.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        DmtToast.makeNeutralToast(context2, strLIZIZ).show();
                    } else {
                        Integer num = objectRef.element;
                        if (num != null && num.intValue() == 2) {
                            DmtToast.makeNeutralToast(context, ResUtilKt.getString(R.string.__res_0x7f117b9f)).show();
                        } else {
                            Integer num2 = objectRef.element;
                            if (num2 != null && num2.intValue() == 1) {
                                DmtToast.makeNeutralToast(context, ResUtilKt.getString(R.string.__res_0x7f117ba2)).show();
                            }
                        }
                    }
                    EventBusWrapper.post(new FavoriteFollowedFolderRefreshEvent());
                    Integer numLIZ2 = c0mc72.LIZ();
                    if (numLIZ2 != null && numLIZ2.intValue() == 3002281) {
                        Function0<Unit> function03 = function02;
                        if (function03 != null) {
                            function03.invoke();
                        }
                        C0MC6.LIZJ(context, favoritesFolderInfo, textView, enterFrom, false);
                    } else {
                        FavoritesFolderInfo favoritesFolderInfo2 = favoritesFolderInfo;
                        Integer num3 = objectRef.element;
                        if (num3 != null && num3.intValue() == 1) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        favoritesFolderInfo2.setFollowStatus(i);
                        Long id2 = favoritesFolderInfo.getId();
                        if (id2 != null) {
                            jLongValue = id2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Integer followStatus2 = favoritesFolderInfo.getFollowStatus();
                        if (followStatus2 != null) {
                            iIntValue2 = followStatus2.intValue();
                        } else {
                            iIntValue2 = 1;
                        }
                        EventBusWrapper.post(new Object(jLongValue, iIntValue2) { // from class: X.01Fy
                            public final long LIZ;
                            public final int LIZIZ;

                            public final Object[] LIZ() {
                                return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
                            }

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (obj instanceof C346301Fy) {
                                    return CheckNpe.checkEqual(((C346301Fy) obj).LIZ(), LIZ());
                                }
                                return false;
                            }

                            public final int hashCode() {
                                return Objects.hash(LIZ());
                            }

                            public final String toString() {
                                return CheckNpe.toStringFormat("FollowCollectFolderChangeEvent:%s,%s", LIZ());
                            }

                            {
                                this.LIZ = jLongValue;
                                this.LIZIZ = iIntValue2;
                            }
                        });
                        Function0<Unit> function04 = function0;
                        if (function04 != null) {
                            function04.invoke();
                        }
                        Integer followStatus3 = favoritesFolderInfo.getFollowStatus();
                        Long id3 = favoritesFolderInfo.getId();
                        if (followStatus3 != null) {
                            followStatus3.intValue();
                            if (id3 != null) {
                                id3.longValue();
                                Event event = new Event("collects_folder_status_change", System.currentTimeMillis(), null);
                                event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("collects_id_str", id3.toString()), TuplesKt.to("follow_status", followStatus3)));
                                EventCenter.enqueueEvent(event);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 25), new AConsumerS100S0100000_13((Function1) new ALambdaS18S1400000_13(context, (Context) function02, (Function0<Unit>) favoritesFolderInfo, (FavoritesFolderInfo) textView, (TextView) enterFrom, (String) 0), 25));
        }
    }
}
