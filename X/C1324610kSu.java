package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import com.ss.android.ugc.aweme.material.ui.MaterialDetailItemFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324610kSu extends FragmentPagerAdapter {
    public C1324760kT9 a;
    public String b;
    public String c;
    public String d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        AbstractC1325470kUI<?> abstractC1325470kUI;
        List<MaterialStruct> items;
        C1324760kT9 c1324760kT9 = this.a;
        if (c1324760kT9 != null && (abstractC1325470kUI = c1324760kT9.LIZIZ) != null && (items = abstractC1325470kUI.getItems()) != null) {
            return items.size();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1324610kSu(FragmentManager fragmentManager) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        MaterialStruct materialStruct;
        AbstractC1325470kUI<?> abstractC1325470kUI;
        List<MaterialStruct> items;
        C1324760kT9 c1324760kT9 = this.a;
        if (c1324760kT9 != null && (abstractC1325470kUI = c1324760kT9.LIZIZ) != null && (items = abstractC1325470kUI.getItems()) != null) {
            materialStruct = items.get(i);
        } else {
            materialStruct = null;
        }
        String str = this.c;
        String str2 = this.b;
        String str3 = this.d;
        MaterialDetailItemFragment materialDetailItemFragment = new MaterialDetailItemFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("material_detail_item", materialStruct);
        bundle.putString("from_group_id", str);
        bundle.putString("material_music_id", str2);
        bundle.putString("enter_from", str3);
        materialDetailItemFragment.setArguments(bundle);
        return materialDetailItemFragment;
    }
}
