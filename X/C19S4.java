package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.MensaEventPriority;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19S4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19S4 extends C19S5 {
    public static final C19S4 LIZ = new C19S4();
    public static final MensaEventPriority LIZIZ = MensaEventPriority.ORIGIN;
    public static final C19S1 LIZJ = C19S1.LIZIZ;

    @Override // X.C19S5
    public final MensaEventPriority LIZ() {
        return LIZIZ;
    }

    @Override // X.C19S5
    public final C19SN LIZIZ() {
        return LIZJ;
    }

    public static MensaEventFunction LJ(MensaContext mContext, TextExtraStruct textExtraStruct) {
        MensaEventFunction mensaEventFunction;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        if (textExtraStruct == null) {
            return MensaEventFunction.OTHER;
        }
        int type = textExtraStruct.getType();
        if (type != 0) {
            if (type != 1) {
                if (type != 5 && type != 65285) {
                    mensaEventFunction = MensaEventFunction.OTHER;
                } else {
                    mensaEventFunction = MensaEventFunction.SEARCH_WORDS;
                }
            } else if (textExtraStruct.isCommerce()) {
                mensaEventFunction = MensaEventFunction.AD_HASHTAG;
            } else {
                mensaEventFunction = MensaEventFunction.HASHTAG;
            }
        } else {
            int subtype = textExtraStruct.getSubtype();
            if (subtype != 1) {
                if (subtype != 2 && subtype != 5 && subtype != 9) {
                    if (!TextUtils.isEmpty(textExtraStruct.getAwemeId())) {
                        mensaEventFunction = MensaEventFunction.CO_SHOOT;
                    } else {
                        mensaEventFunction = MensaEventFunction.AT;
                    }
                } else {
                    mensaEventFunction = MensaEventFunction.COMMENT;
                }
            } else {
                mensaEventFunction = MensaEventFunction.CO_SHOOT;
            }
        }
        if (mensaEventFunction == MensaEventFunction.OTHER) {
            if (mContext.getMParams().LJJLIIIJJI) {
                mensaEventFunction = MensaEventFunction.CONTENT_TRANS;
            }
            mContext.getMParams().LJJLIIIJJI = false;
        }
        return mensaEventFunction;
    }

    @Override // X.C19S5
    public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
        Aweme aweme;
        TextExtraStruct textExtraStruct;
        Intrinsics.checkNotNullParameter(mEvent, "mEvent");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        VideoItemParams videoItemParams = mContext.getMParams().LIZJ;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (textExtraStruct = mContext.getMParams().LJJIZ) == null) {
            return null;
        }
        C21593119Vu.LIZ(videoItemParams, aweme, C19RT.LIZJ(mContext), textExtraStruct, MapsKt__MapsKt.mapOf(TuplesKt.to("searchEntityWordsMap", mContext.getMParams().LIZLLL()), TuplesKt.to("item_rank", Integer.valueOf(videoItemParams.LJIJ() + 1))), mContext);
        return LJ(mContext, textExtraStruct);
    }
}
