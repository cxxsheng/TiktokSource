package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerMultiCategoryTabView;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerNormalTabView;
import com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432290nGa extends AbsPagerAdapter {
    public final WeakReference<LifecycleOwner> d;
    public final LiveEffectContextFactoryDelegate$Type e;
    public final LiveEffectScene f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final List<EffectCategoryModel> j;
    public WeakReference<View> k;
    public final Map<String, WeakReference<StickerNormalTabView>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, WeakReference<StickerMultiCategoryTabView>> f3324m;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.j).size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (i >= ((ArrayList) this.j).size()) {
            return null;
        }
        return ((EffectCategoryModel) ((ArrayList) this.j).get(i)).getName();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    @Override // com.bytedance.android.live.uikit.viewpager.AbsPagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View getView(int r15, android.view.View r16, android.view.ViewGroup r17) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1432290nGa.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1432290nGa(Context context, WeakReference<LifecycleOwner> lifecycleOwner, LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, boolean z, boolean z2, String parentTabKey) {
        super(context, LayoutInflater.from(context));
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(parentTabKey, "parentTabKey");
        this.d = lifecycleOwner;
        this.e = type;
        this.f = scene;
        this.g = z;
        this.h = z2;
        this.i = parentTabKey;
        this.j = new ArrayList();
        this.l = new LinkedHashMap();
        this.f3324m = new LinkedHashMap();
    }
}
