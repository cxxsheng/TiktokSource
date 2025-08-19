package X;

import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.mensa.config.FeedVideoTitleEventExp;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaObserverForwarder;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaFunctionType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19SJ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SJ {
    public C21583819Sf LIZ;
    public final SparseArray<List<C19S5>> LIZIZ;

    public C19SJ() {
        SparseArray<List<C19S5>> sparseArray = new SparseArray<>();
        sparseArray.put(1, new ArrayList());
        sparseArray.put(2, new ArrayList());
        sparseArray.put(8, new ArrayList());
        sparseArray.put(4, new ArrayList());
        sparseArray.put(16, new ArrayList());
        sparseArray.put(32, new ArrayList());
        sparseArray.put(64, new ArrayList());
        this.LIZIZ = sparseArray;
    }

    public final void LIZ(C19SN c19sn, MensaContext mensaContext) {
        MensaFunctionType mensaFunctionType;
        Aweme aweme = mensaContext.getMParams().LIZ;
        if (aweme != null && aweme.isDelete()) {
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        List<C19S5> list = this.LIZIZ.get(c19sn.LIZ);
        if (list != null) {
            for (C19S5 c19s5 : list) {
                MensaEventFunction mensaEventFunctionLIZLLL = c19s5.LIZLLL(c19sn, mensaContext, string);
                if (mensaEventFunctionLIZLLL != null) {
                    if (mensaEventFunctionLIZLLL != MensaEventFunction.OTHER) {
                        C19SF.LIZJ(mensaContext, c19sn.LIZ(), mensaEventFunctionLIZLLL.getValue(), string);
                    }
                    String[] strArr = FeedVideoTitleEventExp.LIZ;
                    if (FeedVideoTitleEventExp.LIZ(C19RT.LJ(mensaContext))) {
                        if (!Intrinsics.areEqual(c19sn, C19S0.LIZIZ) && !Intrinsics.areEqual(c19sn, C1030860cp7.LIZIZ)) {
                            if (Intrinsics.areEqual(c19sn, C19S2.LIZIZ)) {
                                mensaFunctionType = MensaFunctionType.MORE;
                            } else {
                                int i = C19S7.LIZ[mensaEventFunctionLIZLLL.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                if (i == 5) {
                                                    mensaFunctionType = MensaFunctionType.COMMENT;
                                                }
                                            } else {
                                                mensaFunctionType = MensaFunctionType.AT;
                                            }
                                        } else {
                                            mensaFunctionType = MensaFunctionType.CO_SHOOT;
                                        }
                                    } else {
                                        mensaFunctionType = MensaFunctionType.SEARCH_WORDS;
                                    }
                                } else {
                                    mensaFunctionType = MensaFunctionType.HASHTAG;
                                }
                            }
                        } else {
                            mensaFunctionType = MensaFunctionType.CAPTION;
                        }
                        if (mensaFunctionType != null) {
                            C19SF.LJ(mensaContext, mensaFunctionType);
                        }
                    }
                    MensaObserverForwarder observerForwarder = mensaContext.getObserverForwarder();
                    if (observerForwarder != null) {
                        Iterator<C19TB> it = observerForwarder.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LJIILIIL(mensaContext, c19sn, mensaEventFunctionLIZLLL);
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handle ");
                    sb.append(c19sn.getClass().getSimpleName());
                    sb.append(" by ");
                    sb.append(c19s5.getClass().getSimpleName());
                    C1241470iIo.LIZIZ(mensaContext, StringBuilderCache.release(sb), false);
                    return;
                }
            }
        }
    }
}
