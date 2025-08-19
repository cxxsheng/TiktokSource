package Y;

import X.C18IZ;
import X.C18J8;
import X.C21302618Ib;
import X.C21303418Ij;
import X.C21304818Ix;
import X.InterfaceC21302418Hz;
import android.content.ContentResolver;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class AConsumerS49S0400000_44 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS49S0400000_44 aConsumerS49S0400000_44, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C21302618Ib c21302618Ib = (C21302618Ib) aConsumerS49S0400000_44.l0;
            C21304818Ix c21304818Ix = (C21304818Ix) aConsumerS49S0400000_44.l1;
            C18IZ c18iz = (C18IZ) aConsumerS49S0400000_44.l2;
            ContentResolver contentResolver = (ContentResolver) aConsumerS49S0400000_44.l3;
            c21302618Ib.getClass();
            Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(c21304818Ix, contentResolver, 18)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44(c18iz, 84), new AConsumerS289S0200000_44(c18iz, c21304818Ix, 5)), "params: XCreateCalendarE…ntifier}\")\n            })");
            return;
        }
        if (!Intrinsics.areEqual(obj, Boolean.FALSE)) {
            return;
        }
        C21302618Ib c21302618Ib2 = (C21302618Ib) aConsumerS49S0400000_44.l0;
        C21304818Ix c21304818Ix2 = (C21304818Ix) aConsumerS49S0400000_44.l1;
        C18IZ c18iz2 = (C18IZ) aConsumerS49S0400000_44.l2;
        ContentResolver contentResolver2 = (ContentResolver) aConsumerS49S0400000_44.l3;
        c21302618Ib2.getClass();
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(c21304818Ix2, contentResolver2, 17)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS289S0200000_44(c18iz2, c21302618Ib2, 4), new AConsumerS131S0100000_44(c18iz2, 83)), "private fun createAction…   )\n            })\n    }");
    }

    public static final void accept$1(AConsumerS49S0400000_44 aConsumerS49S0400000_44, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            C21303418Ij c21303418Ij = (C21303418Ij) aConsumerS49S0400000_44.l0;
            C18J8 c18j8 = (C18J8) aConsumerS49S0400000_44.l1;
            CompletionBlock completionBlock = (CompletionBlock) aConsumerS49S0400000_44.l2;
            ContentResolver contentResolver = (ContentResolver) aConsumerS49S0400000_44.l3;
            c21303418Ij.getClass();
            Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(c18j8, contentResolver, 22)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44(completionBlock, 89), new AConsumerS289S0200000_44(completionBlock, c18j8, 8)), "params: XCreateCalendarE…ntifier}\")\n            })");
            return;
        }
        if (!Intrinsics.areEqual(obj, Boolean.FALSE)) {
            return;
        }
        C21303418Ij c21303418Ij2 = (C21303418Ij) aConsumerS49S0400000_44.l0;
        C18J8 c18j82 = (C18J8) aConsumerS49S0400000_44.l1;
        CompletionBlock completionBlock2 = (CompletionBlock) aConsumerS49S0400000_44.l2;
        ContentResolver contentResolver2 = (ContentResolver) aConsumerS49S0400000_44.l3;
        c21303418Ij2.getClass();
        Intrinsics.checkNotNullExpressionValue(Single.fromCallable(new ACallableS137S0200000_44(c18j82, contentResolver2, 21)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS289S0200000_44(completionBlock2, c21303418Ij2, 7), new AConsumerS131S0100000_44(completionBlock2, 88)), "private fun createAction…   )\n            })\n    }");
    }

    public AConsumerS49S0400000_44(C21302618Ib c21302618Ib, C21304818Ix c21304818Ix, C18IZ c18iz, XBridgePlatformType xBridgePlatformType, ContentResolver contentResolver, int i) {
        this.$t = i;
        this.l0 = c21302618Ib;
        this.l1 = c21304818Ix;
        this.l2 = c18iz;
        this.l3 = contentResolver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AConsumerS49S0400000_44(C21303418Ij c21303418Ij, C21303418Ij c21303418Ij2, C18J8 c18j8, CompletionBlock<InterfaceC21302418Hz> completionBlock, XBridgePlatformType xBridgePlatformType, ContentResolver contentResolver) {
        this.$t = contentResolver;
        this.l0 = c21303418Ij;
        this.l1 = c21303418Ij2;
        this.l2 = c18j8;
        this.l3 = xBridgePlatformType;
    }
}
