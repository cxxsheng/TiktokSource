package X;

import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.AbsDaoProvider;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20449014tB extends AbsDaoProvider implements InterfaceC20443614sJ {
    @Override // X.InterfaceC20443614sJ
    public final int LIZIZ() {
        return 0;
    }

    @Override // X.InterfaceC20443614sJ
    public final boolean LJJJIL(Message msg, long j) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return false;
    }

    @Override // X.InterfaceC20443614sJ
    public final String getCreator() {
        return "";
    }

    @Override // X.InterfaceC20443614sJ
    public final boolean insertOrUpdate(ShareMergeMsgDbModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return false;
    }

    @Override // X.InterfaceC20443614sJ
    public final TableSchema getTableSchema() {
        return new TableSchema("", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20449014tB(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20443614sJ
    public final List<ShareMergeMsgDbModel> LJ(long j, String cardConversationId, List<Long> msgId) {
        Intrinsics.checkNotNullParameter(cardConversationId, "cardConversationId");
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
