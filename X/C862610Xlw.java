package X;

import Y.ACListenerS58S0100000_21;
import Y.AObserverS251S0100000_21;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.experiment.SearchCommentCardDescLineAB;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.widget.CenterVerticalWithMarginImageSpan;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchTextTimeMobEvent;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xlw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862610Xlw extends SearchBasePresenter {
    public Long i;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        this.i = Long.valueOf(System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        Long l = this.i;
        if (l != null) {
            c0(System.currentTimeMillis() - l.longValue());
        }
        this.i = null;
    }

    public final void onDescClickEvent() {
        C861140XjZ c861140XjZ;
        QLiveData<C861570XkG> qLiveData;
        List<Comment> list;
        Comment comment;
        QContext qContext = getQContext();
        if (qContext != null && (c861140XjZ = (C861140XjZ) qContext.vmOfManager(C861140XjZ.class)) != null && (qLiveData = c861140XjZ.n) != null) {
            String cid = null;
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.SINGLE_COMMENT);
            c861570XkG.LIZJ = 0;
            c861570XkG.LIZLLL = 0;
            c861570XkG.LJIIIIZZ = 1;
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams != null && (list = searchCardParams.n) != null && (comment = (Comment) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                cid = comment.getCid();
            }
            c861570XkG.LJIIIZ = cid;
            c861570XkG.LJIIJ = "click_search_single_comment_card";
            qLiveData.postValue(c861570XkG);
        }
    }

    public final void c0(long j) {
        ItemMobParam itemMobParam;
        Integer numValueOf;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams == null || (itemMobParam = searchCardParams.LIZJ()) == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        SearchTextTimeMobEvent searchTextTimeMobEvent = new SearchTextTimeMobEvent();
        searchTextTimeMobEvent.LJJJJZ = "general_search";
        searchTextTimeMobEvent.LJJJLIIL = "aweme_single_quality_comment";
        searchTextTimeMobEvent.LJJJJZI = Long.valueOf(j);
        searchTextTimeMobEvent.LJJIJL = itemMobParam.LJIILJJIL;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchTextTimeMobEvent.LJ("is_aladdin", "0", c8398039t);
        searchTextTimeMobEvent.LJ("log_pb", itemMobParam.LJIILLIIL, c8398039t);
        searchTextTimeMobEvent.LJJIL = itemMobParam.LJIIL;
        searchTextTimeMobEvent.LJJIIZI = (String) ((LinkedHashMap) itemMobParam.LJJJIL).get("search_result_id");
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null && (interfaceC862100Xl7 = searchCardParams2.a) != null) {
            numValueOf = Integer.valueOf(interfaceC862100Xl7.getDisplayPosition());
        } else {
            numValueOf = null;
        }
        searchTextTimeMobEvent.LJ("rank", String.valueOf(numValueOf), c8398039t);
        searchTextTimeMobEvent.LJJJLL = itemMobParam.LJFF;
        searchTextTimeMobEvent.post();
        this.i = Long.valueOf(System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        C861140XjZ c861140XjZ;
        QLiveData<C861570XkG> qLiveData;
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView;
        String text;
        int i;
        List<Comment> list;
        Comment comment;
        Intrinsics.checkNotNullParameter(model, "model");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.tv_desc);
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        CenterVerticalWithMarginImageSpan centerVerticalWithMarginImageSpan = null;
        if ((textView instanceof MaxLinesEllipsizeEndTextView) && (maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) textView) != null) {
            maxLinesEllipsizeEndTextView.setForceAddMore(false);
            maxLinesEllipsizeEndTextView.setOptLineBreak(true);
            int i2 = SearchUiQualityUpgradeHelper.LIZ;
            maxLinesEllipsizeEndTextView.setTextViewWidth(SearchUiQualityUpgradeHelper.LIZIZ(C14HI.LIZIZ(context, null, null) - (((int) C850710XIs.LIZIZ(16)) * 2)));
            maxLinesEllipsizeEndTextView.LJJIIJZLJL(3);
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams == null || (list = searchCardParams.n) == null || (comment = (Comment) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || (text = comment.getText()) == null) {
                text = "";
            }
            Context context2 = maxLinesEllipsizeEndTextView.getContext();
            maxLinesEllipsizeEndTextView.setOptLineBreak(false);
            Lazy lazy = SearchCommentCardDescLineAB.LIZ;
            if (((Number) lazy.getValue()).intValue() > 0) {
                maxLinesEllipsizeEndTextView.setMaxLines(((Number) lazy.getValue()).intValue());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) " ");
            if (C0Z8X.LIZ(maxLinesEllipsizeEndTextView.getContext())) {
                i = R.drawable.__res_0x7f0856cb;
            } else {
                i = R.drawable.__res_0x7f0856cc;
            }
            Drawable drawable = ContextCompat.getDrawable(context2, i);
            if (drawable != null) {
                int iLIZIZ = DimensUtilKt.LIZIZ(34);
                int iLIZIZ2 = DimensUtilKt.LIZIZ(20);
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ.isLargeFontMode()) {
                    float currentFontScale = iLargeFontModeServiceLIZ.getCurrentFontScale();
                    drawable.setBounds(0, 0, (int) (iLIZIZ * currentFontScale), (int) (iLIZIZ2 * currentFontScale));
                } else {
                    drawable.setBounds(0, 0, iLIZIZ, iLIZIZ2);
                }
                centerVerticalWithMarginImageSpan = new CenterVerticalWithMarginImageSpan(drawable, 0, 2);
            }
            spannableStringBuilder2.setSpan(centerVerticalWithMarginImageSpan, 0, 1, 17);
            spannableStringBuilder2.append(EmojiViewHelper.convertToEmojiSpan(maxLinesEllipsizeEndTextView.getContext(), text, maxLinesEllipsizeEndTextView.getLineHeight()));
            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
            maxLinesEllipsizeEndTextView.setText(spannableStringBuilder);
            if (spannableStringBuilder.length() > 0) {
                maxLinesEllipsizeEndTextView.setVisibility(0);
            } else {
                maxLinesEllipsizeEndTextView.setVisibility(8);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS58S0100000_21(this, 5));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView, new ViewOnTouchListenerC1210960hVb() { // from class: X.0Xlx
        });
        QContext qContext = getQContext();
        if (qContext != null && (c861140XjZ = (C861140XjZ) qContext.vmOfManager(C861140XjZ.class)) != null && (qLiveData = c861140XjZ.n) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new AObserverS251S0100000_21(this, 6));
        }
    }
}
