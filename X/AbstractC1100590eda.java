package X;

import com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource;
import com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0eda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1100590eda<CONV_TYPE extends IConversationModel> implements IConvDataSource<CONV_TYPE> {
    public final InterfaceC1100530edU<CONV_TYPE, ?> LIZ;
    public IConvListObserver<? super CONV_TYPE> LIZIZ;
    public final C1100640edf LIZJ;

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final void destroy() {
        this.LIZ.getConvStore().LIZIZ(this.LIZJ);
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final boolean hasData() {
        return !LIZ(true, false).isEmpty();
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final void start() {
        this.LIZ.getConvStore().LIZ(this.LIZJ);
        if (this.LIZ.getPigeonOptions().LJJIL) {
            this.LIZJ.onLoadConversationListPage(IConvDataSource.DefaultImpls.getConversationList$default(this, false, false, 3, null), true);
        } else {
            this.LIZJ.onLoadConversationList(IConvDataSource.DefaultImpls.getConversationList$default(this, false, false, 3, null));
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final void setObserver(IConvListObserver<? super CONV_TYPE> iConvListObserver) {
        this.LIZIZ = iConvListObserver;
    }

    public AbstractC1100590eda(InterfaceC1100530edU<CONV_TYPE, ?> pigeonChannel) {
        Intrinsics.checkNotNullParameter(pigeonChannel, "pigeonChannel");
        this.LIZ = pigeonChannel;
        this.LIZJ = new C1100640edf(this);
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final Object getConversationByID(String bizConversationId) {
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        IConversationModel conversation = this.LIZ.getConvStore().getConversation(bizConversationId);
        if (conversation == null) {
            return null;
        }
        return conversation;
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvDataSource
    public final List<CONV_TYPE> LIZ(boolean z, boolean z2) {
        new Ref.ObjectRef();
        return this.LIZ.getConvStore().LIZJ(this.LIZ.getInboxType());
    }
}
