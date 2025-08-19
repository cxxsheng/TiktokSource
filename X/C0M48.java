package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M48, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M48 extends AbsPagerAdapter {
    public final int a;
    public final List<Aweme> b;
    public final Context c;
    public final Fragment d;
    public final C0M43 e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.b).size();
    }

    public final void LJJ(C566590M3y dataParams) {
        List<Aweme> list;
        Intrinsics.checkNotNullParameter(dataParams, "dataParams");
        int i = dataParams.LIZIZ;
        if (i == 0) {
            List<Aweme> list2 = dataParams.LIZ;
            if (list2 != null) {
                ((ArrayList) this.b).clear();
                ((ArrayList) this.b).addAll(list2);
            }
        } else if (i == 1 && (list = dataParams.LIZ) != null) {
            ((ArrayList) this.b).addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final void unbindView(View view) {
        Object tag;
        if (view != null) {
            tag = view.getTag(this.a);
        } else {
            tag = null;
        }
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.core.BasicFuncVideoViewHolder");
        C1312390k9C c1312390k9C = (C1312390k9C) tag;
        C1312100k8j c1312100k8j = c1312390k9C.d;
        C1312400k9D listener = c1312390k9C.e;
        c1312100k8j.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) c1312100k8j.i).remove(listener);
        Iterator it = ((ArrayList) c1312390k9C.a).iterator();
        while (it.hasNext()) {
            ((C0M49) it.next()).unbind();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object any) {
        Object tag;
        C0M44 c0m44;
        String aid;
        String aid2;
        View view;
        Intrinsics.checkNotNullParameter(any, "any");
        if ((any instanceof View) && (view = (View) any) != null) {
            tag = view.getTag(this.a);
        } else {
            tag = null;
        }
        if (tag instanceof C0M44) {
            c0m44 = (C0M44) tag;
        } else {
            c0m44 = null;
        }
        int count = getCount();
        for (int i = 0; i < count; i++) {
            Aweme aweme = (Aweme) ((ArrayList) this.b).get(i);
            if (c0m44 != null) {
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme2 = c0m44.getAweme();
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (TextUtils.equals(aid, aid2)) {
                    return i;
                }
            }
        }
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0M48(FragmentActivity context, Fragment fragment, C0M43 viewModel) {
        super(context, LayoutInflater.from(context));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = R.id.bql;
        this.b = new ArrayList();
        this.c = context;
        this.d = fragment;
        this.e = viewModel;
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        C0M44 c1312390k9C;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.mInflater, R.layout.__res_0x7f0d055f, viewGroup, false);
        }
        Object tag = view.getTag(this.a);
        C0L5V c0l5v = null;
        if (!(tag instanceof C0M44) || (c1312390k9C = (C0M44) tag) == null) {
            Intrinsics.checkNotNull(view);
            Fragment fragment = this.d;
            if (fragment instanceof C0M47) {
                c0l5v = ((C0M47) fragment).c;
            }
            c1312390k9C = new C1312390k9C(this.c, fragment, view, c0l5v);
            view.setTag(this.a, c1312390k9C);
        }
        Aweme aweme = (Aweme) ((ArrayList) this.b).get(i);
        C0M43 c0m43 = this.e;
        Intrinsics.checkNotNull(c0m43);
        c1312390k9C.LJFF(new C0M4A(aweme, c0m43));
        Intrinsics.checkNotNull(view);
        return view;
    }
}
