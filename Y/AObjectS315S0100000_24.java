package Y;

import X.C0MS0;
import X.C1093670eSQ;
import X.C1729700v0H;
import X.C21594819Wl;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.widget.TextView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.comment.CommentSharePanelHorSharePanelViewHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.adapter.v2.viewholder.SharePanelHeadViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class AObjectS315S0100000_24 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS315S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS315S0100000_24 aObjectS315S0100000_24, Object obj) {
        return ((C1093670eSQ) aObjectS315S0100000_24.l0).p.AU0((Aweme) obj);
    }

    public static final Object invoke$5(AObjectS315S0100000_24 aObjectS315S0100000_24, Object obj) {
        DuxTextView duxTextView = (DuxTextView) aObjectS315S0100000_24.l0;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 3002119) {
                DmtToast.makeNeutralToast(duxTextView.getContext(), "已超上限，设置为公开作品后继续").show();
                return null;
            }
            DmtToast.makeNeutralToast(duxTextView.getContext(), "点赞失败").show();
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS315S0100000_24 aObjectS315S0100000_24, Object obj) {
        IMConversation iMConversation;
        TextView textView;
        CharSequence charSequenceLIZIZ;
        String strLJIILIIL;
        int iIntValue = ((Number) obj).intValue();
        TextView textView2 = ((CommentSharePanelHorSharePanelViewHolder) aObjectS315S0100000_24.l0).LIZLLL;
        if (textView2 == null || textView2.getMaxLines() != iIntValue) {
            TextView textView3 = ((CommentSharePanelHorSharePanelViewHolder) aObjectS315S0100000_24.l0).LIZLLL;
            if (textView3 != null) {
                textView3.setMaxLines(iIntValue);
            }
            CommentSharePanelHorSharePanelViewHolder commentSharePanelHorSharePanelViewHolder = (CommentSharePanelHorSharePanelViewHolder) aObjectS315S0100000_24.l0;
            IMContact iMContact = commentSharePanelHorSharePanelViewHolder.LJIIL;
            if (iMContact instanceof IMUser) {
                IMUser iMUser = (IMUser) iMContact;
                TextView textView4 = commentSharePanelHorSharePanelViewHolder.LIZLLL;
                if (textView4 != null) {
                    if (iMUser != null && (strLJIILIIL = C1729700v0H.LJIILIIL(iMUser)) != null && strLJIILIIL.length() != 0) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(C0MS0.LIZIZ(strLJIILIIL));
                        TextPaint paint = textView4.getPaint();
                        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                        charSequenceLIZIZ = C21594819Wl.LIZIZ(spannableStringBuilder, paint, commentSharePanelHorSharePanelViewHolder.LIZ, textView4.getMaxLines(), 0, 0);
                    } else {
                        charSequenceLIZIZ = "";
                    }
                    textView4.setText(charSequenceLIZIZ);
                }
            } else if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && (textView = commentSharePanelHorSharePanelViewHolder.LIZLLL) != null) {
                IMProxy.get().getShareService().LJJJJZI(iMConversation, textView, false, Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS315S0100000_24 aObjectS315S0100000_24, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (((SharePanelHeadViewHolder) aObjectS315S0100000_24.l0).d.getMaxLines() != iIntValue) {
            ((SharePanelHeadViewHolder) aObjectS315S0100000_24.l0).d.setMaxLines(iIntValue);
            SharePanelHeadViewHolder sharePanelHeadViewHolder = (SharePanelHeadViewHolder) aObjectS315S0100000_24.l0;
            IMContact iMContact = sharePanelHeadViewHolder.b;
            if (iMContact instanceof IMUser) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                sharePanelHeadViewHolder.j2((IMUser) iMContact);
            } else if (iMContact instanceof IMConversation) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
                sharePanelHeadViewHolder.i2((IMConversation) iMContact);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS315S0100000_24 aObjectS315S0100000_24, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (((com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder) aObjectS315S0100000_24.l0).d.getMaxLines() != iIntValue) {
            ((com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder) aObjectS315S0100000_24.l0).d.setMaxLines(iIntValue);
            com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder sharePanelHeadViewHolder = (com.ss.android.ugc.aweme.im.sdk.share.panel.viewholder.SharePanelHeadViewHolder) aObjectS315S0100000_24.l0;
            IMContact iMContact = sharePanelHeadViewHolder.c;
            if (iMContact instanceof IMUser) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                sharePanelHeadViewHolder.k2((IMUser) iMContact);
            } else if (iMContact instanceof IMConversation) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
                sharePanelHeadViewHolder.j2((IMConversation) iMContact);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS315S0100000_24 aObjectS315S0100000_24, Object obj) {
        int stickerType;
        Map map = (Map) aObjectS315S0100000_24.l0;
        IEmojiType iEmojiType = (IEmojiType) obj;
        if (iEmojiType != null) {
            if (iEmojiType.LIZLLL() != null) {
                stickerType = iEmojiType.LIZLLL().getStickerType();
            } else {
                stickerType = -1;
            }
            map.put("tab_name", EmojiBusinessMobHelper.LJII(Integer.valueOf(iEmojiType.LIZIZ()), Integer.valueOf(stickerType)));
            if (iEmojiType.getResourceId() > 0) {
                map.put("emoji_set_id", String.valueOf(iEmojiType.getResourceId()));
                return null;
            }
            return null;
        }
        return null;
    }
}
