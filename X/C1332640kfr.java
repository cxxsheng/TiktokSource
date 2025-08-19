package X;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.challenge.model.ChallengeSelectParams;
import com.ss.android.ugc.aweme.challenge.ui.SingleLineExpandableTextView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332640kfr extends RecyclerView.ViewHolder {
    public final BehaviorSubject<Challenge> a;
    public final CompositeDisposable b;
    public final ChallengeSelectParams c;
    public final SparseIntArray d;
    public final Set<String> e;
    public final SingleLineExpandableTextView f;
    public final DmtTextView g;
    public final RemoteImageView h;
    public final DmtTextView i;
    public final ImageView j;
    public final DmtTextView k;
    public final LottieAnimationView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f3222m;
    public Disposable n;
    public Challenge o;
    public int p;

    public final void i2(boolean z) {
        UIUtils.setViewVisibility(this.l, 8);
        if (z) {
            UIUtils.setText(this.k, this.itemView.getContext().getString(R.string.__res_0x7f1110b8));
            this.k.setBackground(null);
            View view = this.itemView;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getResources(), R.color.__res_0x7f060040));
            return;
        }
        UIUtils.setText(this.k, this.itemView.getContext().getString(R.string.__res_0x7f1110b7));
        this.k.setBackgroundResource(R.drawable.__res_0x7f080f3a);
        this.itemView.setBackground(null);
    }

    public final void h2(Challenge challenge, String str) {
        String cid;
        if (TextUtils.equals("show", str) && (cid = challenge.getCid()) != null) {
            if (this.e.contains(cid)) {
                return;
            } else {
                this.e.add(cid);
            }
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("anchor_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilder.appendParam("entrance_type", this.c.LJ());
        eventMapBuilder.appendParam("tag_id", challenge.getCid());
        eventMapBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_challenge_detail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendViewHolder", "com.ss.android.ugc.aweme.challenge.ui.select.recommend.ChallengeRecommendViewHolder", "mobChallengeDesc", "(Lcom/ss/android/ugc/aweme/discover/model/Challenge;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1332640kfr(View itemView, BehaviorSubject<Challenge> currentChallengeSubject, CompositeDisposable compositeDisposable, ChallengeSelectParams params, SparseIntArray collapsedStatus, Set<String> mobSet) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(currentChallengeSubject, "currentChallengeSubject");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(collapsedStatus, "collapsedStatus");
        Intrinsics.checkNotNullParameter(mobSet, "mobSet");
        this.a = currentChallengeSubject;
        this.b = compositeDisposable;
        this.c = params;
        this.d = collapsedStatus;
        this.e = mobSet;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1vn_res_0x7f0ab52a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (SingleLineExpandableTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1vv_res_0x7f0ab532);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mpi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.h = remoteImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1vw_res_0x7f0ab533);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mpk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cjm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p8__res_0x7f0a6b9a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.l = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c_8_res_0x7f0a19b6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.f3222m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        remoteImageView.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(C08SH.LIZ(2)));
    }
}
