package X;

import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.graphics.Typeface;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.android.flexbox.FlexboxLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.poi.model.RankInfoStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387461IRh extends C0M0N implements C0M2M {
    public ConstraintLayout b;
    public DuxTextView c;
    public DuxTextView d;
    public FlexboxLayout e;
    public DuxTextView f;
    public SmartImageView g;
    public Aweme h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2387461IRh(IDetailFeedContext<DetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    public final void U(NearbyHotRankPoiStruct nearbyHotRankPoiStruct) {
        String rankNameWithCity;
        DuxTextView duxTextView;
        String rankPosition;
        boolean z;
        String rankPosition2;
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 != null) {
            RankInfoStruct rankInfo = nearbyHotRankPoiStruct.getRankInfo();
            if (rankInfo != null && (rankPosition2 = rankInfo.getRankPosition()) != null && StringExtKt.isNotNullOrEmpty(rankPosition2)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                duxTextView2.setVisibility(0);
            } else {
                duxTextView2.setVisibility(8);
            }
        }
        DuxTextView duxTextView3 = this.c;
        String rankNameWithCity2 = null;
        if (duxTextView3 != null) {
            RankInfoStruct rankInfo2 = nearbyHotRankPoiStruct.getRankInfo();
            if (rankInfo2 != null) {
                rankPosition = rankInfo2.getRankPosition();
            } else {
                rankPosition = null;
            }
            duxTextView3.setText(rankPosition);
        }
        Context contextP = getFeedContext().getContextP();
        if (contextP != null && (duxTextView = this.c) != null) {
            Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(contextP, "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT;
            }
            duxTextView.setTypeface(fontSync);
        }
        DuxTextView duxTextView4 = this.d;
        if (duxTextView4 != null) {
            duxTextView4.setText(nearbyHotRankPoiStruct.getHotName());
        }
        RankInfoStruct rankInfo3 = nearbyHotRankPoiStruct.getRankInfo();
        if (rankInfo3 != null && (rankNameWithCity = rankInfo3.getRankNameWithCity()) != null && rankNameWithCity.length() != 0) {
            FlexboxLayout flexboxLayout = this.e;
            if (flexboxLayout != null) {
                flexboxLayout.setVisibility(0);
            }
            DuxTextView duxTextView5 = this.f;
            if (duxTextView5 != null) {
                RankInfoStruct rankInfo4 = nearbyHotRankPoiStruct.getRankInfo();
                if (rankInfo4 != null) {
                    rankNameWithCity2 = rankInfo4.getRankNameWithCity();
                }
                duxTextView5.setText(rankNameWithCity2);
            }
            if (nearbyHotRankPoiStruct.getPoiIcon() != null) {
                FrescoHelper.LIZJ(this.g, nearbyHotRankPoiStruct.getPoiIcon());
                return;
            }
            SmartImageView smartImageView = this.g;
            if (smartImageView == null) {
                return;
            }
            smartImageView.setActualImageResource(R.drawable.__res_0x7f084a98);
            return;
        }
        FlexboxLayout flexboxLayout2 = this.e;
        if (flexboxLayout2 == null) {
            return;
        }
        flexboxLayout2.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r14) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2387461IRh.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        C0M0O c0m0o;
        PublishSubject<C0UTE> publishSubjectLJJIL;
        Disposable disposableSubscribe;
        super.onFirstBind(qModel);
        this.b = (ConstraintLayout) getQuery().find(R.id.r1y).viewNullable();
        this.c = (DuxTextView) getQuery().find(R.id.r14).viewNullable();
        this.d = (DuxTextView) getQuery().find(R.id.r15).viewNullable();
        this.e = (FlexboxLayout) getQuery().find(R.id.r13).viewNullable();
        this.f = (DuxTextView) getQuery().find(R.id.r12).viewNullable();
        this.g = (SmartImageView) getQuery().find(R.id.r1z).viewNullable();
        InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
        if ((feedContextNullable instanceof C0M0O) && (c0m0o = (C0M0O) feedContextNullable) != null && (publishSubjectLJJIL = c0m0o.LJJIL()) != null && (disposableSubscribe = publishSubjectLJJIL.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 430), 115), new AConsumerS106S0100000_19((Function1) AFLambdaS356S0000000_4.get$arr$(192), 115))) != null) {
            C03WC.LIZIZ(disposableSubscribe, getDetailFeedContext().getActivity());
        }
    }
}
