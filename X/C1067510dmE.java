package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067510dmE extends BaseAdapter<InterfaceC1033450ctI> {
    public final LifecycleOwner x;
    public final C117Y y;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = this.mItems.get(i);
        if (obj instanceof C1033460ctJ) {
            return 0;
        }
        if (obj instanceof C1033440ctH) {
            return 1;
        }
        return super.getItemViewType(i);
    }

    public C1067510dmE(Fragment lifecycleOwner, C117Y c117y) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.x = lifecycleOwner;
        this.y = c117y;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                RecyclerView.ViewHolder viewHolderOnCreateViewHolder = onCreateViewHolder(parent, i);
                Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
                return viewHolderOnCreateViewHolder;
            }
            int i2 = C1067500dmD.j;
            LifecycleOwner lifecycleOwner = this.x;
            C117Y c117y = this.y;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d12dd, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1067500dmD(lifecycleOwner, c117y, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        int i3 = C1067520dmF.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d12dc, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1067520dmF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        DuxTextView duxTextView;
        if (viewHolder instanceof C1067520dmF) {
            C1067520dmF c1067520dmF = (C1067520dmF) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            InterfaceC1033450ctI data = (InterfaceC1033450ctI) obj;
            c1067520dmF.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            if ((data instanceof C1033460ctJ) && (duxTextView = c1067520dmF.a) != null) {
                duxTextView.setText(((C1033460ctJ) data).LIZ);
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C1067500dmD)) {
            return;
        }
        C1067500dmD c1067500dmD = (C1067500dmD) viewHolder;
        Object obj2 = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        InterfaceC1033450ctI data2 = (InterfaceC1033450ctI) obj2;
        c1067500dmD.getClass();
        Intrinsics.checkNotNullParameter(data2, "data");
        if (!(data2 instanceof C1033440ctH)) {
            C1080120e6Z.LIZ("CFSelectViewHolder: bind -> data is not CFSelectUserItem, return");
            return;
        }
        C1033440ctH c1033440ctH = (C1033440ctH) data2;
        c1067500dmD.h = c1033440ctH;
        User user = c1033440ctH.LIZ;
        RelationUserNameBlock relationUserNameBlock = c1067500dmD.g;
        if (relationUserNameBlock != null) {
            relationUserNameBlock.LIZ(user);
        }
        String strLIZIZ = UserNameUtils.LIZIZ(user, "");
        SmartAvatarImageView smartAvatarImageView = c1067500dmD.c;
        if (smartAvatarImageView != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(user.getAvatarThumb()));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
            lightenImageRequestBuilderLoad.resize(DimensUtilKt.LIZIZ(48), DimensUtilKt.LIZIZ(48));
            lightenImageRequestBuilderLoad.into(smartAvatarImageView);
            lightenImageRequestBuilderLoad.display();
            smartAvatarImageView.setContentDescription(strLIZIZ);
        }
        DuxCheckBox duxCheckBox = c1067500dmD.e;
        if (duxCheckBox != null) {
            duxCheckBox.setChecked(c1033440ctH.LIZLLL);
        }
        InterfaceC1082820eAv interfaceC1082820eAv = c1067500dmD.f;
        if (interfaceC1082820eAv == null) {
            return;
        }
        interfaceC1082820eAv.LIZIZ(user.getSecUid(), 0, null);
    }
}
