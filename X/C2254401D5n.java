package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.1D5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254401D5n extends LayoutInflater {
    public final Scene LIZ;
    public LayoutInflater LIZIZ;

    public final void LIZ() {
        Context contextRequireSceneContext;
        if (this.LIZIZ != null) {
            return;
        }
        if (this.LIZ.getTheme() == 0) {
            contextRequireSceneContext = this.LIZ.requireActivity();
        } else {
            contextRequireSceneContext = this.LIZ.requireSceneContext();
        }
        this.LIZIZ = this.LIZ.requireActivity().getLayoutInflater().cloneInContext(contextRequireSceneContext);
        LayoutInflater.Filter filter = getFilter();
        if (filter != null) {
            this.LIZIZ.setFilter(filter);
        }
        LayoutInflater.Factory2 factory2 = getFactory2();
        if (factory2 != null) {
            this.LIZIZ.setFactory2(factory2);
            return;
        }
        LayoutInflater.Factory factory = getFactory();
        if (factory == null) {
            return;
        }
        this.LIZIZ.setFactory(factory);
    }

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        return new C2254401D5n(context, this.LIZ);
    }

    @Override // android.view.LayoutInflater
    public final void setFactory(LayoutInflater.Factory factory) {
        super.setFactory(factory);
        LayoutInflater layoutInflater = this.LIZIZ;
        if (layoutInflater != null) {
            layoutInflater.setFactory(factory);
        }
    }

    @Override // android.view.LayoutInflater
    public final void setFactory2(LayoutInflater.Factory2 factory2) {
        super.setFactory2(factory2);
        LayoutInflater layoutInflater = this.LIZIZ;
        if (layoutInflater != null) {
            layoutInflater.setFactory2(factory2);
        }
    }

    public C2254401D5n(Context context, Scene scene) {
        super(context);
        this.LIZ = scene;
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i, ViewGroup viewGroup) {
        LIZ();
        return this.LIZIZ.inflate(i, viewGroup);
    }

    @Override // android.view.LayoutInflater
    public final View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup) {
        LIZ();
        return this.LIZIZ.inflate(xmlPullParser, viewGroup);
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i, ViewGroup viewGroup, boolean z) {
        LIZ();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZIZ, i, viewGroup, z);
    }

    @Override // android.view.LayoutInflater
    public final View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z) {
        LIZ();
        return this.LIZIZ.inflate(xmlPullParser, viewGroup, z);
    }
}
