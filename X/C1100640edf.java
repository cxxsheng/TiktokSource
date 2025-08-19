package X;

import com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [CONV_TYPE] */
/* renamed from: X.0edf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100640edf<CONV_TYPE> implements IConvListObserver<CONV_TYPE> {
    public final /* synthetic */ AbstractC1100590eda<CONV_TYPE> LIZ;

    public C1100640edf(AbstractC1100590eda<CONV_TYPE> abstractC1100590eda) {
        this.LIZ = abstractC1100590eda;
    }

    /* JADX WARN: Incorrect types in method signature: (TCONV_TYPE;)V */
    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final void onDeleteConversation(IConversationModel conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LIZ.getClass();
        IConvListObserver<? super CONV_TYPE> iConvListObserver = this.LIZ.LIZIZ;
        if (iConvListObserver != 0) {
            iConvListObserver.onDeleteConversation(conversation);
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
    public final void onCreateConversation(Object conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LIZ.getClass();
        IConvListObserver<? super CONV_TYPE> iConvListObserver = this.LIZ.LIZIZ;
        if (iConvListObserver != 0) {
            iConvListObserver.onCreateConversation(conversation);
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
    public final void onLoadConversationList(List<? extends CONV_TYPE> conversations) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        AbstractC1100590eda<CONV_TYPE> abstractC1100590eda = this.LIZ;
        IConvListObserver<? super CONV_TYPE> iConvListObserver = abstractC1100590eda.LIZIZ;
        if (iConvListObserver != 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : conversations) {
                abstractC1100590eda.getClass();
                arrayList.add(obj);
            }
            iConvListObserver.onLoadConversationList(arrayList);
        }
    }

    /* JADX WARN: Incorrect types in method signature: (TCONV_TYPE;Ljava/util/List<+Lcom/ss/android/ecom/pigeon/base/api/IMMember;>;)V */
    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onAddMembers(IConversationModel conversation, List members) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(members, "members");
        this.LIZ.getClass();
        IConvListObserver<? super CONV_TYPE> iConvListObserver = this.LIZ.LIZIZ;
        if (iConvListObserver != 0) {
            iConvListObserver.onAddMembers(conversation, members);
        }
    }

    /* JADX WARN: Incorrect types in method signature: (TCONV_TYPE;Ljava/util/List<+Lcom/ss/android/ecom/pigeon/base/api/IMMember;>;)V */
    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void onRemoveMembers(IConversationModel conversation, List members) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(members, "members");
        this.LIZ.getClass();
        IConvListObserver<? super CONV_TYPE> iConvListObserver = this.LIZ.LIZIZ;
        if (iConvListObserver != 0) {
            iConvListObserver.onRemoveMembers(conversation, members);
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
    public final void onUpdateConversation(Object conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.LIZ.getClass();
        IConvListObserver<? super CONV_TYPE> iConvListObserver = this.LIZ.LIZIZ;
        if (iConvListObserver != 0) {
            iConvListObserver.onUpdateConversation(conversation, i);
        }
    }

    @Override // com.ss.android.ecom.pigeon.conv.datasource.IConvListObserver
    public final void onLoadConversationListPage(List<? extends CONV_TYPE> conversations, boolean z) {
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        AbstractC1100590eda<CONV_TYPE> abstractC1100590eda = this.LIZ;
        IConvListObserver<? super CONV_TYPE> iConvListObserver = abstractC1100590eda.LIZIZ;
        if (iConvListObserver != 0) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : conversations) {
                abstractC1100590eda.getClass();
                arrayList.add(obj);
            }
            iConvListObserver.onLoadConversationListPage(arrayList, z);
        }
    }
}
