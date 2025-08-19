package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.RenamedArrayMap;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VEApiComponentProxy;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723420SJd extends PagerAdapter {
    public final AppCompatActivity a;
    public final List<EffectCategoryResponse> b;
    public final Function1<String, Unit> c;
    public final Function0<Pair<String, String>> d;
    public final C0S1H e;
    public final VideoPublishEditModel f;
    public final IAudioEffectParam g;
    public final C0SJ8 h;
    public final RenamedArrayMap<Integer, View> i;
    public C0SJZ j;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.b.size() + 1;
    }

    public final C0SJZ LJJ() {
        if (!this.i.isEmpty()) {
            return (C0SJZ) this.i.get(0);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.i.get(Integer.valueOf(i));
        if (view != null) {
            ViewParent parent = view.getParent();
            if (!Intrinsics.areEqual(parent, container)) {
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                container.addView(view);
            }
            return view;
        }
        if (i == 0) {
            C0SJZ c0sjz = new C0SJZ(this.a, i, null, true, this.c, this.d, this.e, this.f, this.g, this.h);
            container.addView(c0sjz);
            this.i.put(Integer.valueOf(i), c0sjz);
            return c0sjz;
        }
        C0SJZ c0sjz2 = new C0SJZ(this.a, i, this.b.get(i - 1), false, this.c, this.d, this.e, this.f, this.g, this.h);
        container.addView(c0sjz2);
        this.i.put(Integer.valueOf(i), c0sjz2);
        return c0sjz2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if ((object instanceof View) && (view = (View) object) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        C0SJZ c0sjz;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.setPrimaryItem(container, i, object);
        if ((object instanceof C0SJZ) && (c0sjz = (C0SJZ) object) != null) {
            this.j = c0sjz;
        }
    }

    public C723420SJd(AppCompatActivity context, List categoryEffectList, Function1 function1, Function0 function0, C0S1H c0s1h, VideoPublishEditModel mModel, AudioEffectParam audioEffectParam) {
        VEApiComponentProxy voiceEffectApi = VEApiComponentProxy.a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryEffectList, "categoryEffectList");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(voiceEffectApi, "voiceEffectApi");
        this.a = context;
        this.b = categoryEffectList;
        this.c = function1;
        this.d = function0;
        this.e = c0s1h;
        this.f = mModel;
        this.g = audioEffectParam;
        this.h = voiceEffectApi;
        this.i = new RenamedArrayMap<>();
    }
}
