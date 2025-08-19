package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.hotspot.channeldialog.view.HotSpotChannelFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kKV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319400kKV extends FragmentPagerAdapter {
    public List<HotSpotBoardTabStruct> a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<HotSpotBoardTabStruct> list = this.a;
        if (list != null) {
            return ((ArrayList) list).size();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1319400kKV(FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        HotSpotBoardTabStruct hotSpotBoardTabStruct;
        List<HotSpotBoardTabStruct> list = this.a;
        if (list != null && (hotSpotBoardTabStruct = (HotSpotBoardTabStruct) ((ArrayList) list).get(i)) != null) {
            return hotSpotBoardTabStruct.getMTabName();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        HotSpotBoardTabStruct hotSpotBoardTabStruct;
        if (TextUtils.equals(getPageTitle(i), "热门作者")) {
            return new C1319490kKe();
        }
        List<HotSpotBoardTabStruct> list = this.a;
        if (list == null || (hotSpotBoardTabStruct = (HotSpotBoardTabStruct) ((ArrayList) list).get(i)) == null) {
            hotSpotBoardTabStruct = new HotSpotBoardTabStruct();
        }
        HotSpotChannelFragment hotSpotChannelFragment = new HotSpotChannelFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("HotSpotBoardTabStruct", hotSpotBoardTabStruct);
        hotSpotChannelFragment.setArguments(bundle);
        return hotSpotChannelFragment;
    }
}
