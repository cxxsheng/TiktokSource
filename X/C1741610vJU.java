package X;

import Y.AConsumerS121S0100000_34;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiResponse;
import com.ss.android.ugc.aweme.emoji.experiment.IMElfEmojiWorkingSetting;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS6S0201100_34;

/* renamed from: X.0vJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741610vJU {
    public final InterfaceC1741840vJr LIZ;
    public final int LIZIZ = ((C776320UQp) IMElfEmojiWorkingSetting.LIZIZ.getValue()).LIZIZ();
    public int LIZJ;
    public final WeakHandler LIZLLL;

    public C1741610vJU(C1740260vHJ c1740260vHJ) {
        this.LIZ = c1740260vHJ;
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.0vKC
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "ElfEmojiNetFetcher_<init>_weakHandler");
        this.LIZLLL = weakHandler;
    }

    public final void LIZIZ(final int i, final int i2, final long j) throws NumberFormatException {
        long jLJ;
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(j));
        if (conversationLJI != null) {
            jLJ = ElfEmojiDataManager.LJ(conversationLJI);
        } else {
            jLJ = 0;
        }
        final C1741600vJT c1741600vJT = new C1741600vJT();
        c1741600vJT.LIZIZ = System.currentTimeMillis();
        this.LIZJ++;
        EmojiApiUtil.LIZIZ.getElfEmojiList(String.valueOf(j), 23, i, i2, jLJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new Function1<ElfEmojiResponse, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiNetFetcher$getNetElfEmoji$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:42:0x015a  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiResponse r11) {
                /*
                    Method dump skipped, instructions count: 408
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiNetFetcher$getNetElfEmoji$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 7), new AConsumerS121S0100000_34(new ALambdaS6S0201100_34(c1741600vJT, this, j, i, 0), 7));
    }

    public static HashMap LIZ(long j, Integer num, Integer num2, String str) {
        HashMap map = new HashMap();
        map.put("conversation_short_id", String.valueOf(j));
        if (num != null) {
            map.put("is_loading", num.toString());
        }
        if (num2 != null) {
            map.put("error_code", num2.toString());
        }
        if (str != null) {
            map.put("error_reason", str);
        }
        return map;
    }
}
