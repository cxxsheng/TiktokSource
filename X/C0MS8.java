package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MS8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MS8 extends C577040MdP<BaseContent> {
    public static final Map<Integer, Class<? extends BaseContent>> LJII = MapsKt__MapsKt.mapOf(TuplesKt.to(30, StoryVideoContent.class), TuplesKt.to(116, ExchangeVideoContent.class), TuplesKt.to(8, ShareAwemeContent.class), TuplesKt.to(77, SharePhotosContent.class), TuplesKt.to(117, ShareLongVideoContent.class), TuplesKt.to(108, ShareCloseFriendContent.class));

    @Override // X.C577040MdP, X.C0MXR
    public final /* bridge */ /* synthetic */ Object LJ() {
        return LJ();
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILIIL */
    public final BaseContent LJ() {
        BaseContent baseContentLJIILJJIL = LJIILJJIL(this.LIZ);
        if (baseContentLJIILJJIL == null) {
            return super.LJ();
        }
        return baseContentLJIILJJIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MS8(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100022)) {
            return new C570850MKi(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (!IMMsgPunishFoldSetting.LIZ()) {
            return false;
        }
        int msgType = eachMsg.getMsgType();
        if (!LJII.containsKey(Integer.valueOf(msgType))) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgType is ");
        sb.append(msgType);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (!C577270Mdm.LJ(eachMsg)) {
            return false;
        }
        String name = null;
        if (msgType == 108) {
            BaseContent baseContentLJIILJJIL = LJIILJJIL(eachMsg);
            if (!(baseContentLJIILJJIL instanceof ShareCloseFriendContent) || baseContentLJIILJJIL == null || baseContentLJIILJJIL.getType() != 10801) {
                return false;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("msgType: ");
        sb2.append(msgType);
        sb2.append(" resolved, content: ");
        T t2 = this.LIZIZ;
        if (t2 != 0) {
            name = t2.getClass().getName();
        }
        sb2.append(name);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        return true;
    }

    public final BaseContent LJIILJJIL(Message message) {
        String name;
        int msgType = message.getMsgType();
        Class<? extends BaseContent> cls = LJII.get(Integer.valueOf(msgType));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msgType: ");
        sb.append(msgType);
        sb.append(" clazz: ");
        if (cls != null) {
            name = cls.getName();
        } else {
            name = null;
        }
        sb.append(name);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (cls != null) {
            BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(message, cls, true);
            if (baseContent == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parse content failed msgType ");
                sb2.append(msgType);
                C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
            }
            return baseContent;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("unknown msgType ");
        sb3.append(msgType);
        C559630LqQ.LJFF(StringBuilderCache.release(sb3), false, false, false, 14);
        return null;
    }
}
