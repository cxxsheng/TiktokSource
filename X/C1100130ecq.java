package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.conv.channel.impl.PigeonChannelBC;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.user.dto.UserLoginResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ecq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100130ecq<CONV_TYPE extends IConversationBCModel, MSG_TYPE extends IMessageBCModel> extends AbstractC1100140ecr {
    public static final /* synthetic */ int LJI = 0;
    public final PigeonChannelBC<CONV_TYPE, MSG_TYPE> LJ;
    public final boolean LJFF;

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageBCModel
    public final String getTalkId() {
        return getOriginalExtValue("talk_id");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.AbsMessage, com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final long LIZJ() {
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(getOriginalExtValue("src_create_time"));
        if (longOrNull != null) {
            return longOrNull.longValue();
        }
        return this.LIZIZ.getCreateAt();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.AbsMessage, com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final String getBizConversationId() {
        if (this.LJFF) {
            return this.LIZIZ.getConversationId();
        }
        return getOriginalExtValue("biz_conversation_id");
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final String getPigeonBizType() {
        String originalExtValue = getOriginalExtValue("PIGEON_BIZ_TYPE");
        if (originalExtValue.length() == 0 || Intrinsics.areEqual(originalExtValue, "0")) {
            return "2";
        }
        return originalExtValue;
    }

    @Override // com.ss.android.ecom.pigeon.message.model.AbsMessage, com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final long getSender() {
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(getOriginalExtValue("src_user_id"));
        if (longOrNull != null) {
            return longOrNull.longValue();
        }
        return this.LIZIZ.getSender();
    }

    @Override // com.ss.android.ecom.pigeon.message.model.AbsMessage
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMessageSingleChatImpl() parent=");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final String getShopId() {
        String str;
        UserLoginResult userInfo;
        String str2;
        if (this.LJ.isForCMode()) {
            if (this.LJ.getPigeonOptions().LJJIII) {
                return String.valueOf(this.LIZ.getUidFromConversationId(this.LIZIZ.getConversationId()));
            }
            C1100350edC c1100350edCLIZ = C1100360edD.LIZ(getBizConversationId(), getPigeonBizType());
            if (c1100350edCLIZ != null && (str2 = c1100350edCLIZ.LIZIZ) != null) {
                return str2;
            }
            return "";
        }
        PigeonSessionInfo pigeonSessionInfoInvoke = this.LJ.getSessionInfoGetter().invoke();
        if (pigeonSessionInfoInvoke != null && (userInfo = pigeonSessionInfoInvoke.getUserInfo()) != null) {
            str = userInfo.LIZIZ;
        } else {
            str = null;
        }
        return String.valueOf(str);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.AbsMessage, com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LJ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOriginExtValue("biz_conversation_id", getBizConversationId());
    }

    @Override // com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void setPigeonBizType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setOriginExtValue("PIGEON_BIZ_TYPE", value);
    }

    @Override // com.ss.android.ecom.pigeon.message.model.AbsMessage, com.ss.android.ecom.pigeon.message.model.IMessageModel
    public final void LJII(long j) {
        this.LIZIZ.setCreatedAt(getCreateTime());
        setOriginExtValue("src_create_time", String.valueOf(j));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100130ecq(PigeonChannelBC<CONV_TYPE, MSG_TYPE> pigeonChannelBC, boolean z, IMProxyClient proxyClient, IMProxyMessage message) {
        super(proxyClient, message);
        Intrinsics.checkNotNullParameter(pigeonChannelBC, "pigeonChannelBC");
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LJ = pigeonChannelBC;
        this.LJFF = z;
    }
}
