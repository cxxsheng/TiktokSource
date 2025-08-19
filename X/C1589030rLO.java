package X;

import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.interactivity.service.richcontent.LiveRichContentEngine;
import com.bytedance.android.livesdk.interactivity.textmessage.model.AudioChatTextMessage;
import com.bytedance.live.richcontent.model.style.ImageStyle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0rLO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589030rLO implements InterfaceC1588860rL7<AbstractC1587520rIx<?>> {
    public final InterfaceC1588880rL9 LIZ;
    public final C1587800rJP LIZIZ;

    @Override // X.InterfaceC1588860rL7
    public final String getName() {
        return "TextMessageRenderTextProcessorV2";
    }

    @Override // X.InterfaceC1588860rL7
    public final void LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        AbstractC1587520rIx<?> message = abstractC1587520rIx;
        Intrinsics.checkNotNullParameter(message, "message");
        message.LJJIIZI = null;
    }

    @Override // X.InterfaceC1588860rL7
    public final View.OnClickListener LIZJ(final InterfaceC1589290rLo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new AbstractViewOnClickListenerC1594540rUH() { // from class: X.0rLW
            @Override // X.AbstractViewOnClickListenerC1594540rUH
            public final void LIZIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                listener.onViewClick(view);
            }

            @Override // X.AbstractViewOnClickListenerC1594540rUH
            public final boolean LIZ(View view, InterfaceC1586960rI3 action, ClickableSpan span) {
                C1587950rJe c1587950rJe;
                InterfaceC1581150r8g interfaceC1581150r8g;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(span, "span");
                if ((action instanceof C1587950rJe) && (c1587950rJe = (C1587950rJe) action) != null && (interfaceC1581150r8g = c1587950rJe.LIZ) != null) {
                    return listener.LIZ(view, interfaceC1581150r8g, span);
                }
                return false;
            }
        };
    }

    @Override // X.InterfaceC1588860rL7
    public final void LIZLLL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        AbstractC1587520rIx<?> message = abstractC1587520rIx;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.LJJIIZI == null) {
            message.LJJIIZI = LJ(message, new C1594220rTl(true, true, (int) (C1587840rJT.LIZIZ * C1588470rKU.LIZIZ(this.LIZ))));
        }
    }

    public final C1589090rLU LJ(AbstractC1587520rIx textMessage, C1594220rTl c1594220rTl) {
        Pair pair;
        long audioDuration;
        boolean z;
        int iLIZJ;
        String str;
        int i;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        InterfaceC1589340rLt interfaceC1589340rLt;
        C961640b1T c961640b1TLIZ;
        C1589550rME c1589550rME;
        if (textMessage instanceof AudioChatTextMessage) {
            C1587800rJP c1587800rJP = this.LIZIZ;
            c1587800rJP.getClass();
            Intrinsics.checkNotNullParameter(textMessage, "textMessage");
            Pair<C1586890rHw, C1586990rI6> pairLIZ = c1587800rJP.LIZ(textMessage);
            C1586890rHw first = pairLIZ.getFirst();
            C1586990rI6 second = pairLIZ.getSecond();
            C1589130rLY c1589130rLY = new C1589130rLY();
            float fLIZIZ = C1588470rKU.LIZIZ(c1587800rJP.LIZJ);
            C1589190rLe c1589190rLeLIZJ = C1596040rWh.LIZJ(first, fLIZIZ, "public_screen");
            List<InterfaceC1589480rM7> contents = c1589190rLeLIZJ.LIZ;
            Intrinsics.checkNotNullParameter(contents, "contents");
            ((ArrayList) c1589130rLY.LIZ).addAll(contents);
            c1589130rLY.LIZIZ = c1589190rLeLIZJ.LIZIZ;
            String strRelease = "";
            for (InterfaceC1589480rM7 interfaceC1589480rM7 : c1589190rLeLIZJ.LIZ) {
                if ((interfaceC1589480rM7 instanceof C1589550rME) && (c1589550rME = (C1589550rME) interfaceC1589480rM7) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(c1589550rME.LIZLLL);
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            if (((IAudioChatMessage) textMessage.LIZIZ).getAudioDuration() < 1000) {
                audioDuration = 1;
            } else {
                audioDuration = ((IAudioChatMessage) textMessage.LIZIZ).getAudioDuration() / 1000;
            }
            if (((IAudioChatMessage) textMessage.LIZIZ).getReadStatus() == 0) {
                z = true;
            } else {
                z = false;
            }
            int iLIZJ2 = (int) (C1621630sBy.LIZJ(14.0f) * fLIZIZ);
            if (1 <= audioDuration && audioDuration < 6) {
                iLIZJ = (int) (C1621630sBy.LIZJ(32.0f) * fLIZIZ);
                str = "audio_comment/comment_short.json";
            } else if (6 <= audioDuration && audioDuration < 11) {
                iLIZJ = (int) (C1621630sBy.LIZJ(45.0f) * fLIZIZ);
                str = "audio_comment/comment_mid.json";
            } else {
                iLIZJ = (int) (C1621630sBy.LIZJ(65.0f) * fLIZIZ);
                str = "audio_comment/comment_long.json";
            }
            C1589200rLf c1589200rLf = new C1589200rLf(str);
            ImageStyle.AdjustType adjustType = ImageStyle.AdjustType.EXACTLY;
            if (z) {
                i = 255;
            } else {
                i = 178;
            }
            c1589130rLY.LIZ(new C1596930rY8(c1589200rLf, new ImageStyle(adjustType, iLIZJ2, iLIZJ, 0.0f, 0, 0, ImageStyle.PlaceHolderType.FIX_SIZE, null, null, iLIZJ, iLIZJ2, null, 0, C1621630sBy.LIZJ(5.0f), i, 1030584), new C1587950rJe(new InterfaceC1581150r8g() { // from class: X.0rJ6
            }), null));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(audioDuration);
            sb2.append('\"');
            String strRelease2 = StringBuilderCache.release(sb2);
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#b2ffffff");
            }
            c1589130rLY.LIZ(new C1589550rME(strRelease2, new C1595890rWS(Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor)), new C1587950rJe(new InterfaceC1581150r8g() { // from class: X.0rJ6
            }), 8));
            String content = ((IAudioChatMessage) textMessage.LIZIZ).getContent();
            IText rtfContent = ((IAudioChatMessage) textMessage.LIZIZ).getRtfContent();
            if (rtfContent != null) {
                c1589130rLY.LIZ(new C1589550rME("\n", (C1595890rWS) null, (C1587950rJe) null, 14));
                AnonymousClass0671.LIZ.getClass();
                C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(rtfContent, c1587800rJP.LIZIZ(textMessage));
                int i2 = C1596040rWh.LIZ;
                List<InterfaceC1589480rM7> contents2 = C1596040rWh.LIZJ(c1586890rHwLIZIZ, C1588470rKU.LIZIZ(c1587800rJP.LIZJ), "public_screen").LIZ;
                Intrinsics.checkNotNullParameter(contents2, "contents");
                ((ArrayList) c1589130rLY.LIZ).addAll(contents2);
            } else if (content != null && !TextUtils.isEmpty(content)) {
                c1589130rLY.LIZ(new C1589550rME("\n", (C1595890rWS) null, (C1587950rJe) null, 14));
                c1589130rLY.LIZ(new C1589550rME(content, new C1595890rWS(-1), (C1587950rJe) null, 12));
            }
            String strRelease3 = strRelease + C1621630sBy.LJJIIJ(R.string.__res_0x7f118dbb, String.valueOf(audioDuration));
            if (content != null) {
                strRelease3 = strRelease3 + "  " + content + "  ";
            }
            for (InterfaceC1589480rM7 interfaceC1589480rM72 : c1589190rLeLIZJ.LIZ) {
                if ((interfaceC1589480rM72 instanceof InterfaceC1589340rLt) && (interfaceC1589340rLt = (InterfaceC1589340rLt) interfaceC1589480rM72) != null && (c961640b1TLIZ = interfaceC1589340rLt.LIZ()) != null && !TextUtils.isEmpty(c961640b1TLIZ.LIZ) && c961640b1TLIZ.LIZIZ == 1) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease3);
                    sb3.append(c961640b1TLIZ.LIZ);
                    strRelease3 = StringBuilderCache.release(sb3);
                }
            }
            second.LIZLLL = strRelease3;
            Pair pair2 = new Pair(new C1589190rLe(CollectionsKt___CollectionsKt.toMutableList((Collection) c1589130rLY.LIZ), c1589130rLY.LIZIZ), second);
            pair = new Pair(pair2.getFirst(), pair2.getSecond());
        } else {
            C1587800rJP c1587800rJP2 = this.LIZIZ;
            c1587800rJP2.getClass();
            Intrinsics.checkNotNullParameter(textMessage, "textMessage");
            Pair<C1586890rHw, C1586990rI6> pairLIZ2 = c1587800rJP2.LIZ(textMessage);
            C1586890rHw first2 = pairLIZ2.getFirst();
            C1586990rI6 second2 = pairLIZ2.getSecond();
            int i3 = C1596040rWh.LIZ;
            Pair pair3 = new Pair(C1596040rWh.LIZJ(first2, C1588470rKU.LIZIZ(c1587800rJP2.LIZJ), "public_screen"), second2);
            pair = new Pair(pair3.getFirst(), pair3.getSecond());
        }
        return new C1589090rLU(LiveRichContentEngine.LIZ().LIZ().LJ((C1589190rLe) pair.getFirst(), c1594220rTl), (C1586990rI6) pair.getSecond());
    }

    public C1589030rLO(InterfaceC1588880rL9 interfaceC1588880rL9, boolean z, boolean z2) {
        this.LIZ = interfaceC1588880rL9;
        this.LIZIZ = new C1587800rJP(interfaceC1588880rL9, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, X.0rLU] */
    @Override // X.InterfaceC1588860rL7
    public final C1589280rLn LIZ(AbstractC1587520rIx<?> abstractC1587520rIx, C1589400rLz config, final InterfaceC1589170rLc<AbstractC1587520rIx<?>> interfaceC1589170rLc) {
        final AbstractC1587520rIx<?> message = abstractC1587520rIx;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(config, "config");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1589090rLU c1589090rLU = message.LJJIIZI;
        boolean z = c1589090rLU instanceof C1589090rLU;
        T t2 = c1589090rLU;
        if (!z) {
            t2 = 0;
        }
        objectRef.element = t2;
        if (t2 == 0) {
            objectRef.element = LJ(message, new C1594220rTl(true, config.LIZ, (int) (C1587840rJT.LIZIZ * C1588470rKU.LIZIZ(this.LIZ))));
        }
        if (!((C1589090rLU) objectRef.element).LIZ.LIZIZ) {
            LiveRichContentEngine.LIZ().LIZ().LIZLLL(((C1589090rLU) objectRef.element).LIZ, new C1594220rTl(true, config.LIZ, (int) (C1587840rJT.LIZIZ * C1588470rKU.LIZIZ(this.LIZ))), new InterfaceC1595970rWa() { // from class: X.0rLN
                @Override // X.InterfaceC1595970rWa
                public final void LIZIZ(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                }

                @Override // X.InterfaceC1595970rWa
                public final void LIZLLL(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    InterfaceC1589170rLc<AbstractC1587520rIx<?>> interfaceC1589170rLc2 = interfaceC1589170rLc;
                    if (interfaceC1589170rLc2 != null) {
                        interfaceC1589170rLc2.LIZ(message, new C1589280rLn(rendResult.LIZ, objectRef.element.LIZIZ));
                    }
                }
            });
        }
        C1589090rLU c1589090rLU2 = (C1589090rLU) objectRef.element;
        return new C1589280rLn(c1589090rLU2.LIZ.LIZ, c1589090rLU2.LIZIZ);
    }
}
