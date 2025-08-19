package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MP4, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MP4 extends C577040MdP<SayHelloContent> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final int LJIIIIZZ() {
        return 3;
    }

    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 3;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final SayHelloContent LJ() {
        SayHelloContent sayHelloContent = (SayHelloContent) super.LJ();
        if (sayHelloContent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e99));
            sb.append(']');
            sayHelloContent.setMsgHint(StringBuilderCache.release(sb));
        }
        return sayHelloContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MP4(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100066)) {
            return new C0MP5(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 1011 && eachMsg.getMsgType() != 1002 && eachMsg.getMsgType() != 9997 && eachMsg.getMsgType() != 1010) {
            return false;
        }
        return true;
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        List<Emoji> listSubList;
        SayHelloContent sayHelloContent = (SayHelloContent) baseContent;
        if (sayHelloContent != null) {
            ArrayList arrayList = new ArrayList();
            List<Emoji> emojiList = sayHelloContent.getEmojiList(this.LIZ);
            if (emojiList != null && (listSubList = emojiList.subList(0, 4)) != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = listSubList.iterator();
                while (it.hasNext()) {
                    UrlModel animateUrl = ((Emoji) it.next()).getAnimateUrl();
                    if (animateUrl != null) {
                        arrayList2.add(animateUrl);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new C1746200vQt((UrlModel) it2.next(), null, null, null, null, false, false, null, null, false, null, null, 8190));
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }
}
