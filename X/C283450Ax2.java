package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ax2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283450Ax2 extends FragmentPagerAdapter {
    public final List<AbstractC1019390cWc> a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a).size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C283450Ax2(FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = new ArrayList();
    }

    @Override // com.bytedance.ies.uikit.viewpager.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        return (Fragment) ((ArrayList) this.a).get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        String string;
        Bundle arguments = ((Fragment) ((ArrayList) this.a).get(i)).getArguments();
        if (arguments == null || (string = arguments.getString(MiPushMessage.KEY_TITLE)) == null) {
            return "";
        }
        return string;
    }
}
