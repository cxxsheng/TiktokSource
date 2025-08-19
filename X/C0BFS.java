package X;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.locallife.model.album.TabInfo;
import com.bytedance.locallife.pdp.album.CustomAlbumActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BFS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BFS extends C0B01 {
    public final List<TabInfo> f;
    public final Context g;
    public final boolean h;
    public final int i;
    public final int j;
    public final Lazy k;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        int size = this.f.size();
        if (size <= 3) {
            float fLIZJ = ((C305480BrT.LIZJ() - C1878450ysC.LIZ(this.g, 32.0f)) / size) - C1878450ysC.LIZ(this.g, 16.0f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.f.get(i).getTabName());
            sb.append('(');
            sb.append(this.f.get(i).getTabCount());
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            if (((Paint) this.k.getValue()).measureText(strRelease) > fLIZJ) {
                String tabName = this.f.get(i).getTabName();
                if (tabName == null) {
                    return "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("...(");
                sb2.append(this.f.get(i).getTabCount());
                sb2.append(')');
                String strRelease2 = StringBuilderCache.release(sb2);
                for (int length = tabName.length(); -1 < length; length--) {
                    String strSubstring = tabName.substring(0, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Paint paint = (Paint) this.k.getValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strSubstring);
                    sb3.append(strRelease2);
                    if (paint.measureText(StringBuilderCache.release(sb3)) <= fLIZJ) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strSubstring);
                        sb4.append(strRelease2);
                        return StringBuilderCache.release(sb4);
                    }
                }
            } else {
                return strRelease;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.f.get(i).getTabName());
        sb5.append('(');
        sb5.append(this.f.get(i).getTabCount());
        sb5.append(')');
        return StringBuilderCache.release(sb5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BFS(List tabList, final FragmentManager fragmentManager, CustomAlbumActivity context, int i) {
        new C0B00<Fragment>(fragmentManager) { // from class: X.0B01
            public final FragmentManager c;
            public FragmentTransaction d;
            public ViewGroup e;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void startUpdate(ViewGroup viewGroup) {
                this.e = viewGroup;
            }

            {
                this.c = fragmentManager;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void finishUpdate(ViewGroup viewGroup) {
                FragmentTransaction fragmentTransaction = this.d;
                if (fragmentTransaction != null) {
                    fragmentTransaction.commitAllowingStateLoss();
                    this.d = null;
                    this.c.executePendingTransactions();
                }
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object obj) {
                if (((Fragment) obj).getView() == view) {
                    return true;
                }
                return false;
            }

            public static String makeFragmentName(int i2, long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("android:switcher:");
                sb.append(i2);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(j);
                return StringBuilderCache.release(sb);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup viewGroup, int i2) {
                int i3;
                if (this.d == null) {
                    this.d = this.c.beginTransaction();
                }
                C0BFS c0bfs = (C0BFS) this;
                String strMakeFragmentName = makeFragmentName(viewGroup.getId(), (c0bfs.j * 10) + i2);
                Fragment fragmentFindFragmentByTag = this.c.findFragmentByTag(strMakeFragmentName);
                if (fragmentFindFragmentByTag != null) {
                    this.d.attach(fragmentFindFragmentByTag);
                } else {
                    if (i2 == 0 && c0bfs.h) {
                        i3 = c0bfs.i;
                    } else {
                        i3 = 0;
                    }
                    String tabId = c0bfs.f.get(i2).getTabId();
                    if (tabId == null) {
                        tabId = "";
                    }
                    fragmentFindFragmentByTag = new C16HG();
                    Bundle bundle = new Bundle();
                    bundle.putInt("tab_index", i2);
                    bundle.putString("tab_id", tabId);
                    bundle.putInt("scroll_index", i3);
                    fragmentFindFragmentByTag.setArguments(bundle);
                    this.d.add(viewGroup.getId(), fragmentFindFragmentByTag, strMakeFragmentName);
                }
                if (fragmentFindFragmentByTag != this.b) {
                    fragmentFindFragmentByTag.setMenuVisibility(false);
                    fragmentFindFragmentByTag.setUserVisibleHint(false);
                }
                return fragmentFindFragmentByTag;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
                if (this.d == null) {
                    this.d = this.c.beginTransaction();
                }
                if (this.c.findFragmentByTag(makeFragmentName(viewGroup.getId(), (((C0BFS) this).j * 10) + i2)) == null) {
                    this.d.detach((Fragment) obj);
                } else {
                    this.a.remove(i2);
                }
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void setPrimaryItem(ViewGroup viewGroup, int i2, Object obj) {
                if (this.a.get(i2) != null) {
                    this.e = viewGroup;
                    Fragment fragment = (Fragment) this.a.get(i2);
                    if (fragment != null) {
                        String strMakeFragmentName = makeFragmentName(viewGroup.getId(), (((C0BFS) this).j * 10) + i2);
                        if (this.c.findFragmentByTag(strMakeFragmentName) == null) {
                            if (this.d == null) {
                                this.d = this.c.beginTransaction();
                            }
                            this.d.add(viewGroup.getId(), fragment, strMakeFragmentName);
                            this.a.remove(i2);
                        }
                    }
                    finishUpdate(viewGroup);
                }
                Fragment fragment2 = (Fragment) obj;
                Fragment fragment3 = this.b;
                if (fragment2 != fragment3) {
                    if (fragment3 != null) {
                        fragment3.setMenuVisibility(false);
                        this.b.setUserVisibleHint(false);
                        this.b.hashCode();
                        if (fragment2 != null) {
                            fragment2.hashCode();
                        }
                        C207611165u.LIZ(new Object() { // from class: X.0B02
                        });
                    }
                    if (fragment2 != null) {
                        fragment2.setMenuVisibility(true);
                        fragment2.setUserVisibleHint(true);
                    }
                    this.b = fragment2;
                }
            }
        };
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = tabList;
        this.g = context;
        this.h = false;
        this.i = 0;
        this.j = i;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 255));
    }
}
