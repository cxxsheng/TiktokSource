package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.searchshare.SearchShareFragment;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xwu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842930xwu extends SearchShareListAdapter {
    public final EnterRelationParams P;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> Q;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter, X.AbstractC1842950xww
    public final Function3<Integer, Integer, View, Unit> LLLLZLLLI() {
        return this.Q;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1842930xwu(SearchShareFragment owner, EnterRelationParams enterRelationParams) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.P = enterRelationParams;
        this.Q = new ALambdaS1021S0100000_36(this, 10);
    }

    public final void LLZ(int i, int i2, View view) {
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1840010xsC interfaceC1840010xsC;
        SharePackage sharePackageSl1;
        Bundle extras;
        if (i != 4) {
            if (i == 6) {
                SearchShareListViewModel searchShareListViewModelLLLZZ = LLLZZ();
                if (searchShareListViewModelLLLZZ != null && (sharePackageSl1 = searchShareListViewModelLLLZZ.sl1()) != null && (extras = sharePackageSl1.getExtras()) != null) {
                    extras.putString("im_share_enter_method", "edit_share_btn_more");
                }
                Function3<? super Integer, ? super Integer, ? super View, Unit> function3 = this.L;
                if (function3 != null) {
                    function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), view);
                    return;
                }
                return;
            }
            return;
        }
        IMContact item = getItem(i2);
        if (item == null) {
            return;
        }
        EnterRelationParams enterRelationParams = this.P;
        if (enterRelationParams != null && (interfaceC1840010xsC = enterRelationParams.H1) != null) {
            Bundle bundle = new Bundle();
            bundle.putStringArray("conversation_ids", (String[]) IMInternalProxy.get().getShareService().LJIILL(new IMContact[]{item}).toArray(new String[0]));
            bundle.putString("im_share_enter_method", this.P.E);
            interfaceC1840010xsC.LIZJ(bundle);
        }
        SearchShareListViewModel searchShareListViewModelLLLZZ2 = LLLZZ();
        if (searchShareListViewModelLLLZZ2 != null) {
            searchShareListViewModelLLLZZ2.ol1(item);
        }
        SearchShareListViewModel searchShareListViewModelLLLZZ3 = LLLZZ();
        if (searchShareListViewModelLLLZZ3 == null || (mutableLiveData = searchShareListViewModelLLLZZ3.f3813m) == null) {
            return;
        }
        mutableLiveData.setValue(Boolean.TRUE);
    }
}
