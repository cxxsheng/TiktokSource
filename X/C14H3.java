package X;

import Y.ACListenerS42S0100000_4;
import Y.AConsumerS127S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.api.LiveNotice;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.LiveAppointmentDetail;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14H3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14H3 extends C14H4 {
    public final String L = "live_appointment";
    public final Lazy M = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(821));

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        View viewLJJJZ = LJJJZ();
        if (viewLJJJZ != null && viewLJJJZ.getVisibility() == 0) {
            LJJLI(false);
        }
    }

    public final void LJJLIIIJILLIZJL() {
        long j;
        long j2;
        String string;
        String aid;
        User author;
        String uid;
        if (this.E == null) {
            LiveNotice liveNotice = (LiveNotice) this.M.getValue();
            LiveAppointmentDetail liveAppointmentDetailLJJL = LJJL();
            long j3 = 0;
            if (liveAppointmentDetailLJJL != null) {
                j = liveAppointmentDetailLJJL.liveStartTime;
            } else {
                j = 0;
            }
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null && (uid = author.getUid()) != null) {
                j2 = Long.parseLong(uid);
            } else {
                j2 = 0;
            }
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (aid = awemeLJJIJLIJ2.getAid()) != null) {
                j3 = Long.parseLong(aid);
            }
            Pair[] pairArr = new Pair[1];
            LiveAppointmentDetail liveAppointmentDetailLJJL2 = LJJL();
            if (liveAppointmentDetailLJJL2 == null || (string = Long.valueOf(liveAppointmentDetailLJJL2.appointmentId).toString()) == null) {
                string = "";
            }
            pairArr[0] = TuplesKt.to("appointment_id", string);
            this.E = liveNotice.subscribeWhthParams(11, j, j2, 0, j3, MapsKt__MapsKt.hashMapOf(pairArr)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 109), 44), new AConsumerS127S0100000_40((Function1) new ALambdaS888S0100000_4(this, 227), 44));
        }
        LJJLI(true);
        LJJLIIIIJ();
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Boolean boolValueOf;
        List<InteractStickerStruct> interactStickerStructs;
        boolean z;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        Integer numLIZ = this.q.LIZ(videoItemParams);
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        if (BottomActionReverseConfig.LIZIZ(aweme, numLIZ, eventType, this.L) || LJJL() == null) {
            return false;
        }
        LiveAppointmentDetail liveAppointmentDetailLJJL = LJJL();
        long j = 0;
        if (liveAppointmentDetailLJJL == null || liveAppointmentDetailLJJL.type != 1) {
            return false;
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (interactStickerStructs = awemeLJJIJLIJ.getInteractStickerStructs()) != null) {
            if ((interactStickerStructs instanceof Collection) && interactStickerStructs.isEmpty()) {
                z = false;
                boolValueOf = Boolean.valueOf(z);
            } else {
                Iterator<T> it = interactStickerStructs.iterator();
                while (it.hasNext()) {
                    if (((InteractStickerStruct) it.next()).getType() == 11) {
                        z = true;
                        break;
                    }
                }
                z = false;
                boolValueOf = Boolean.valueOf(z);
            }
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return false;
        }
        if (C2125008Eb.LIZ(LJJIJLIJ())) {
            return true;
        }
        LiveAppointmentDetail liveAppointmentDetailLJJL2 = LJJL();
        if (liveAppointmentDetailLJJL2 != null && liveAppointmentDetailLJJL2.status == 1) {
            return false;
        }
        LiveAppointmentDetail liveAppointmentDetailLJJL3 = LJJL();
        if (liveAppointmentDetailLJJL3 != null) {
            j = liveAppointmentDetailLJJL3.liveStartTime;
        }
        if (j * 1000 <= System.currentTimeMillis()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) throws Resources.NotFoundException {
        long j;
        Activity activityP;
        Aweme awemeLJJIJLIJ;
        Resources resources;
        String strRelease;
        String strValueOf;
        String strValueOf2;
        View view = (View) this.G.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = (View) this.H.getValue();
        if (view2 != null) {
            view2.setVisibility(0);
        }
        TextView textViewLJJJLL = LJJJLL();
        if (textViewLJJJLL != null) {
            textViewLJJJLL.setVisibility(0);
        }
        LiveAppointmentDetail liveAppointmentDetailLJJL = LJJL();
        if (liveAppointmentDetailLJJL != null) {
            j = liveAppointmentDetailLJJL.liveStartTime;
        } else {
            j = 0;
        }
        long j2 = j * 1000;
        TextView textView = (TextView) this.G.getValue();
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            Long lValueOf = Long.valueOf(j2);
            String strRelease2 = "";
            if (lValueOf == null) {
                strRelease = "";
            } else {
                GregorianCalendar gregorianCalendar = new GregorianCalendar();
                gregorianCalendar.setTimeInMillis(lValueOf.longValue());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(gregorianCalendar.get(2) + 1);
                sb2.append((char) 26376);
                sb2.append(gregorianCalendar.get(5));
                sb2.append((char) 26085);
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            sb.append(' ');
            Long lValueOf2 = Long.valueOf(j2);
            if (lValueOf2 != null) {
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
                gregorianCalendar2.setTime(new Date(lValueOf2.longValue()));
                StringBuilder sb3 = StringBuilderCache.get();
                int i = gregorianCalendar2.get(11);
                if (i <= 9) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('0');
                    sb4.append(i);
                    strValueOf = StringBuilderCache.release(sb4);
                } else {
                    strValueOf = String.valueOf(i);
                }
                sb3.append(strValueOf);
                sb3.append(':');
                int i2 = gregorianCalendar2.get(12);
                if (i2 <= 9) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append('0');
                    sb5.append(i2);
                    strValueOf2 = StringBuilderCache.release(sb5);
                } else {
                    strValueOf2 = String.valueOf(i2);
                }
                sb3.append(strValueOf2);
                strRelease2 = StringBuilderCache.release(sb3);
            }
            sb.append(strRelease2);
            textView.setText(StringBuilderCache.release(sb));
        }
        String string = null;
        Long lValueOf3 = null;
        string = null;
        String string2 = null;
        string = null;
        if (C2125008Eb.LIZ(LJJIJLIJ()) && (awemeLJJIJLIJ = LJJIJLIJ()) != null && awemeLJJIJLIJ.liveAppointmentReserveNums > 0) {
            TextView textViewLJJJLL2 = LJJJLL();
            if (textViewLJJJLL2 != null) {
                Context contextP = LJJIZ().mFeedContext.getContextP();
                if (contextP != null && (resources = contextP.getResources()) != null) {
                    Object[] objArr = new Object[1];
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        lValueOf3 = Long.valueOf(awemeLJJIJLIJ2.liveAppointmentReserveNums);
                    }
                    objArr[0] = LJJJJZ(lValueOf3);
                    string2 = resources.getString(R.string.__res_0x7f111c74, objArr);
                }
                textViewLJJJLL2.setText(string2);
            }
        } else {
            TextView textViewLJJJLL3 = LJJJLL();
            if (textViewLJJJLL3 != null) {
                InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
                if (interfaceC1659530tB6 != null && (activityP = interfaceC1659530tB6.getActivityP()) != null) {
                    string = activityP.getString(R.string.__res_0x7f111bfa);
                }
                textViewLJJJLL3.setText(string);
            }
        }
        C816770VuC.LIZLLL(this, LJJIZ());
        View viewLJJJZ = LJJJZ();
        if (viewLJJJZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJJZ, new ACListenerS42S0100000_4(this, 284));
        }
    }
}
