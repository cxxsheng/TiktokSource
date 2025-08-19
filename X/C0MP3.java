package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MP3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MP3 extends C577040MdP<SayHelloContent> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final int LJIIIIZZ() {
        return 3;
    }

    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MP3(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C0MP2(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        List<Emoji> emojiList;
        List<Emoji> listSubList;
        SayHelloContent sayHelloContent = (SayHelloContent) baseContent;
        if (sayHelloContent == null || (emojiList = sayHelloContent.getEmojiList(this.LIZ)) == null || (listSubList = emojiList.subList(0, 4)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Emoji emoji : listSubList) {
            UrlModel animateUrl = emoji.getAnimateUrl();
            if (animateUrl != null) {
                arrayList.add(new C1746200vQt(animateUrl, emoji.getAnimateType(), null, null, null, false, false, null, null, false, null, null, 8188));
            }
        }
        return arrayList;
    }
}
