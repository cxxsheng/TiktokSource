package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.host.poi.view.tempo.component.PoiEntryItem;
import com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.DrawDecorator;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0yr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1877770yr6 extends FrameLayout implements InterfaceC1871030ygE {
    public static final /* synthetic */ KProperty<Object>[] E;
    public Function1<? super Integer, Unit> A;
    public float B;
    public final Paint C;
    public final Paint D;
    public boolean a;
    public final C1877890yrI b;
    public final C1877950yrO c;
    public final C1878000yrT d;
    public final C1877860yrF e;
    public final C1877870yrG f;
    public final C1877910yrK g;
    public final C1877960yrP h;
    public final C1877980yrR i;
    public final C1877880yrH j;
    public final C1877790yr8 k;
    public final C1877920yrL l;

    /* renamed from: m, reason: collision with root package name */
    public final C1877800yr9 f3847m;
    public final C1877810yrA n;
    public final C1877930yrM o;
    public final C1877970yrQ p;
    public final C1877820yrB q;
    public final C1877830yrC r;
    public final C1877940yrN s;

    /* renamed from: t, reason: collision with root package name */
    public final C1877990yrS f3848t;
    public final C1877840yrD u;
    public final C1877850yrE v;
    public final C1877780yr7 w;
    public final C1877900yrJ x;
    public Function0<Unit> y;
    public Function0<Unit> z;

    public final float getFontScale$locallife_impl_release() {
        return this.B;
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getClipsToBounds() {
        return C1872930yjI.LIZIZ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public DrawDecorator getDrawDecorator() {
        return C1872930yjI.LIZJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public boolean getEnableInterceptRequestLayoutFlag() {
        return C1872930yjI.LIZLLL(this);
    }

    @Override // X.InterfaceC1871030ygE
    public StretchNode getNodeData() {
        return C1872930yjI.LJ(this);
    }

    @Override // X.InterfaceC1871030ygE
    public InterfaceC1872950yjK getShaderIDrawer() {
        return C1872930yjI.LJFF(this);
    }

    public String getSlot() {
        return C1872930yjI.LJI(this);
    }

    @Override // X.InterfaceC1871030ygE
    public NodeViewHolder getViewHolder() {
        return C1872930yjI.LJII(this);
    }

    public final String getEntryIcon$locallife_impl_release() {
        return getValue(this, E[10]);
    }

    public final List<PoiEntryItem> getEntryList$locallife_impl_release() {
        return (List) getValue(this, E[21]);
    }

    public final String getEntryPrefix$locallife_impl_release() {
        return getValue(this, E[13]);
    }

    public final String getEntryPrefixColor$locallife_impl_release() {
        return getValue(this, E[14]);
    }

    public final String getEntryTitle$locallife_impl_release() {
        return getValue(this, E[17]);
    }

    public final String getEntryTitleColor$locallife_impl_release() {
        return getValue(this, E[18]);
    }

    public final String getSubtitle$locallife_impl_release() {
        return getValue(this, E[6]);
    }

    public final String getSubtitleColor$locallife_impl_release() {
        return getValue(this, E[7]);
    }

    public final String getTitle$locallife_impl_release() {
        return getValue(this, E[1]);
    }

    public final String getTitleColor$locallife_impl_release() {
        return getValue(this, E[2]);
    }

    public final int getEntryIconHeight$locallife_impl_release() {
        return getValue(this, E[12]).intValue();
    }

    public final int getEntryIconWidth$locallife_impl_release() {
        return getValue(this, E[11]).intValue();
    }

    public final int getEntryPrefixFontSize$locallife_impl_release() {
        return getValue(this, E[15]).intValue();
    }

    public final int getEntryPrefixFontWeight$locallife_impl_release() {
        return getValue(this, E[16]).intValue();
    }

    public final int getEntryTitleFontSize$locallife_impl_release() {
        return getValue(this, E[19]).intValue();
    }

    public final int getEntryTitleFontWeight$locallife_impl_release() {
        return getValue(this, E[20]).intValue();
    }

    public final boolean getHasArrow$locallife_impl_release() {
        return getValue(this, E[5]).booleanValue();
    }

    public final int getSubtitleFontSize$locallife_impl_release() {
        return getValue(this, E[8]).intValue();
    }

    public final int getSubtitleFontWeight$locallife_impl_release() {
        return getValue(this, E[9]).intValue();
    }

    public final int getTitleFontSize$locallife_impl_release() {
        return getValue(this, E[3]).intValue();
    }

    public final int getTitleFontWeight$locallife_impl_release() {
        return getValue(this, E[4]).intValue();
    }

    public final boolean getUseDarkIcon$locallife_impl_release() {
        return getValue(this, E[22]).booleanValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1877770yr6.class, "isHotel", "isHotel$locallife_impl_release()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1877770yr6.class, MiPushMessage.KEY_TITLE, "getTitle$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1877770yr6.class, "titleColor", "getTitleColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1877770yr6.class, "titleFontSize", "getTitleFontSize$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1877770yr6.class, "titleFontWeight", "getTitleFontWeight$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1877770yr6.class, "hasArrow", "getHasArrow$locallife_impl_release()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1877770yr6.class, "subtitle", "getSubtitle$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1877770yr6.class, "subtitleColor", "getSubtitleColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(C1877770yr6.class, "subtitleFontSize", "getSubtitleFontSize$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(C1877770yr6.class, "subtitleFontWeight", "getSubtitleFontWeight$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryIcon", "getEntryIcon$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryIconWidth", "getEntryIconWidth$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryIconHeight", "getEntryIconHeight$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryPrefix", "getEntryPrefix$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryPrefixColor", "getEntryPrefixColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryPrefixFontSize", "getEntryPrefixFontSize$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryPrefixFontWeight", "getEntryPrefixFontWeight$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryTitle", "getEntryTitle$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryTitleColor", "getEntryTitleColor$locallife_impl_release()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryTitleFontSize", "getEntryTitleFontSize$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryTitleFontWeight", "getEntryTitleFontWeight$locallife_impl_release()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(C1877770yr6.class, "entryList", "getEntryList$locallife_impl_release()Ljava/util/List;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        MutablePropertyReference1Impl mutablePropertyReference1Impl23 = new MutablePropertyReference1Impl(C1877770yr6.class, "useDarkIcon", "getUseDarkIcon$locallife_impl_release()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl23);
        E = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22, mutablePropertyReference1Impl23};
    }

    @Override // X.InterfaceC1871030ygE
    public void setClipsToBounds(boolean z) {
        C1872930yjI.LJIIJJI(this, z);
    }

    @Override // X.InterfaceC1871030ygE
    public void setEnableInterceptRequestLayoutFlag(boolean z) {
        C1872930yjI.LJIIL(this, z);
    }

    public final void setFontScale$locallife_impl_release(float f) {
        this.B = f;
    }

    @Override // X.InterfaceC1871030ygE
    public void setNodeData(StretchNode stretchNode) {
        C1872930yjI.LJIILIIL(this, stretchNode);
    }

    @Override // X.InterfaceC1871030ygE
    public void setShaderIDrawer(InterfaceC1872950yjK interfaceC1872950yjK) {
        C1872930yjI.LJIILJJIL(this, interfaceC1872950yjK);
    }

    @Override // X.InterfaceC1871030ygE
    public void setSlot(String str) {
        C1872930yjI.LJIILL(this, str);
    }

    @Override // X.InterfaceC1871030ygE
    public void setViewHolder(NodeViewHolder nodeViewHolder) {
        C1872930yjI.LJIILLIIL(this, nodeViewHolder);
    }

    public final void setOnClickAddressListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.y = listener;
    }

    public final void setOnClickEntryListItemListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.A = listener;
    }

    public final void setOnClickEntryListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.z = listener;
    }

    public final boolean LIZ(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    public final void setEntryIconHeight$locallife_impl_release(int i) {
        setValue(this, E[12], Integer.valueOf(i));
    }

    public final void setEntryIconWidth$locallife_impl_release(int i) {
        setValue(this, E[11], Integer.valueOf(i));
    }

    public final void setEntryList$locallife_impl_release(List<PoiEntryItem> list) {
        setValue(this, E[21], list);
    }

    public final void setEntryPrefixFontSize$locallife_impl_release(int i) {
        setValue(this, E[15], Integer.valueOf(i));
    }

    public final void setEntryPrefixFontWeight$locallife_impl_release(int i) {
        setValue(this, E[16], Integer.valueOf(i));
    }

    public final void setEntryTitleFontSize$locallife_impl_release(int i) {
        setValue(this, E[19], Integer.valueOf(i));
    }

    public final void setEntryTitleFontWeight$locallife_impl_release(int i) {
        setValue(this, E[20], Integer.valueOf(i));
    }

    public final void setHasArrow$locallife_impl_release(boolean z) {
        setValue(this, E[5], Boolean.valueOf(z));
    }

    public final void setHotel$locallife_impl_release(boolean z) {
        setValue(this, E[0], Boolean.valueOf(z));
    }

    public final void setSubtitle$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, E[6], str);
    }

    public final void setSubtitleColor$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, E[7], str);
    }

    public final void setSubtitleFontSize$locallife_impl_release(int i) {
        setValue(this, E[8], Integer.valueOf(i));
    }

    public final void setSubtitleFontWeight$locallife_impl_release(int i) {
        setValue(this, E[9], Integer.valueOf(i));
    }

    public final void setTitle$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, E[1], str);
    }

    public final void setTitleColor$locallife_impl_release(String str) {
        setValue(this, E[2], str);
    }

    public final void setTitleFontSize$locallife_impl_release(int i) {
        setValue(this, E[3], Integer.valueOf(i));
    }

    public final void setTitleFontWeight$locallife_impl_release(int i) {
        setValue(this, E[4], Integer.valueOf(i));
    }

    public final void setUseDarkIcon$locallife_impl_release(boolean z) {
        setValue(this, E[22], Boolean.valueOf(z));
    }

    public final void setEntryIcon$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, E[10], str);
    }

    public final void setEntryPrefix$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, E[13], str);
    }

    public final void setEntryPrefixColor$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, E[14], str);
    }

    public final void setEntryTitle$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, E[17], str);
    }

    public final void setEntryTitleColor$locallife_impl_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        setValue(this, E[18], str);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.p.v.tem1.w.PoiAddressTempoView", "com_bytedance_locallife_host_poi_view_tempo_widget_PoiAddressTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0yrI] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0yrR] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0yrH] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0yr8] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0yrL] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0yr9] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0yrA] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0yrM] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0yrQ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yrO] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0yrB] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0yrC] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0yrN] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0yrS] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0yrD] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0yrE] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0yr7] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0yrJ] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0yrT] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0yrF] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0yrG] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0yrK] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0yrP] */
    public C1877770yr6(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final Boolean bool = Boolean.FALSE;
        this.b = new ObservableProperty<Boolean>(bool) { // from class: X.0yrI
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                Intrinsics.checkNotNullParameter(property, "property");
                bool3.booleanValue();
                bool2.booleanValue();
                this.a = true;
            }
        };
        this.c = new ObservableProperty<String>() { // from class: X.0yrO
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.d = new ObservableProperty<String>() { // from class: X.0yrT
            {
                super("#161823");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        final int i = 12;
        this.e = new ObservableProperty<Integer>(i) { // from class: X.0yrF
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        final Integer numValueOf = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
        this.f = new ObservableProperty<Integer>(numValueOf) { // from class: X.0yrG
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.g = new ObservableProperty<Boolean>(bool) { // from class: X.0yrK
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                Intrinsics.checkNotNullParameter(property, "property");
                bool3.booleanValue();
                bool2.booleanValue();
                this.a = true;
            }
        };
        this.h = new ObservableProperty<String>() { // from class: X.0yrP
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.i = new ObservableProperty<String>() { // from class: X.0yrR
            {
                super("#16182399");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.j = new ObservableProperty<Integer>(i) { // from class: X.0yrH
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        final int i2 = 400;
        this.k = new ObservableProperty<Integer>(i2) { // from class: X.0yr8
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.l = new ObservableProperty<String>() { // from class: X.0yrL
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        final int i3 = 14;
        this.f3847m = new ObservableProperty<Integer>(i3) { // from class: X.0yr9
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.n = new ObservableProperty<Integer>(i3) { // from class: X.0yrA
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.o = new ObservableProperty<String>() { // from class: X.0yrM
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.p = new ObservableProperty<String>() { // from class: X.0yrQ
            {
                super("#16182399");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.q = new ObservableProperty<Integer>(i) { // from class: X.0yrB
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.r = new ObservableProperty<Integer>(i2) { // from class: X.0yrC
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.s = new ObservableProperty<String>() { // from class: X.0yrN
            {
                super("");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.f3848t = new ObservableProperty<String>() { // from class: X.0yrS
            {
                super("#161823ff");
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, String str, String str2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.u = new ObservableProperty<Integer>(i) { // from class: X.0yrD
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.v = new ObservableProperty<Integer>(numValueOf) { // from class: X.0yrE
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                Intrinsics.checkNotNullParameter(property, "property");
                num2.intValue();
                num.intValue();
                this.a = true;
            }
        };
        this.w = new ObservableProperty<List<? extends PoiEntryItem>>() { // from class: X.0yr7
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, List<? extends PoiEntryItem> list, List<? extends PoiEntryItem> list2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.a.a = true;
            }
        };
        this.x = new ObservableProperty<Boolean>(bool) { // from class: X.0yrJ
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                Intrinsics.checkNotNullParameter(property, "property");
                bool3.booleanValue();
                bool2.booleanValue();
                this.a = true;
            }
        };
        this.B = 1.0f;
        Paint paint = new Paint(1);
        this.C = paint;
        Paint paint2 = new Paint(1);
        this.D = paint2;
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setTextAlign(Paint.Align.CENTER);
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint2.setTextAlign(Paint.Align.CENTER);
    }

    public final Pair LIZIZ(int i, String str) {
        int iBreakText = this.D.breakText(str, 0, str.length(), true, i, null);
        if (iBreakText == str.length()) {
            int i2 = iBreakText - 1;
            String strSubstring = str.substring(0, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = str.substring(i2, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return new Pair(strSubstring, strSubstring2);
        }
        String strSubstring3 = str.substring(0, iBreakText);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = str.substring(iBreakText, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return new Pair(strSubstring3, strSubstring4);
    }

    public final Pair LIZJ(int i, String str) {
        int iBreakText = this.C.breakText(str, 0, str.length(), true, i, null);
        if (iBreakText == str.length()) {
            int i2 = iBreakText - 1;
            String strSubstring = str.substring(0, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = str.substring(i2, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return new Pair(strSubstring, strSubstring2);
        }
        String strSubstring3 = str.substring(0, iBreakText);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = str.substring(iBreakText, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return new Pair(strSubstring3, strSubstring4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0217  */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v44, types: [android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v91 */
    /* JADX WARN: Type inference failed for: r0v92 */
    /* JADX WARN: Type inference failed for: r0v93 */
    /* JADX WARN: Type inference failed for: r0v94 */
    /* JADX WARN: Type inference failed for: r0v95 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r35v0, types: [X.0yr6, android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.03wA, android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v30, types: [X.0yrx, android.view.View] */
    /* JADX WARN: Type inference failed for: r7v8, types: [X.0yrx, android.view.View, java.lang.Object] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r36, int r37) {
        /*
            Method dump skipped, instructions count: 1349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1877770yr6.onMeasure(int, int):void");
    }

    public final C1877740yr3 LIZLLL(int i, String titlePartOne, String titlePartTwo) {
        boolean z;
        final Drawable drawable;
        final Drawable drawable2;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1877740yr3 c1877740yr3 = new C1877740yr3(this.B, context);
        int titleFontSize$locallife_impl_release = getTitleFontSize$locallife_impl_release();
        String titleColor$locallife_impl_release = getTitleColor$locallife_impl_release();
        int titleFontWeight$locallife_impl_release = getTitleFontWeight$locallife_impl_release();
        boolean hasArrow$locallife_impl_release = getHasArrow$locallife_impl_release();
        String subtitle$locallife_impl_release = getSubtitle$locallife_impl_release();
        int subtitleFontSize$locallife_impl_release = getSubtitleFontSize$locallife_impl_release();
        String subtitleColor = getSubtitleColor$locallife_impl_release();
        int subtitleFontWeight$locallife_impl_release = getSubtitleFontWeight$locallife_impl_release();
        Intrinsics.checkNotNullParameter(titlePartOne, "titlePartOne");
        Intrinsics.checkNotNullParameter(titlePartTwo, "titlePartTwo");
        Intrinsics.checkNotNullParameter(subtitleColor, "subtitleColor");
        WidgetUtils.LJFF(titleFontSize$locallife_impl_release, WidgetUtils.LIZJ(titleColor$locallife_impl_release), titleFontWeight$locallife_impl_release, c1877740yr3.a);
        WidgetUtils.LJFF(titleFontSize$locallife_impl_release, WidgetUtils.LIZJ(titleColor$locallife_impl_release), titleFontWeight$locallife_impl_release, c1877740yr3.b);
        c1877740yr3.a.setText(titlePartOne);
        if (titlePartTwo.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            c1877740yr3.b.setVisibility(0);
            c1877740yr3.b.setText(titlePartTwo);
            c1877740yr3.b.setMaxWidth(i);
            ViewGroup.LayoutParams layoutParams = c1877740yr3.a.getLayoutParams();
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1877740yr3.a, layoutParams);
            if (hasArrow$locallife_impl_release && (drawable2 = ContextCompat.getDrawable(c1877740yr3.getContext(), R.drawable.__res_0x7f084d81)) != null) {
                TextView textView = c1877740yr3.b;
                Context context2 = c1877740yr3.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                final int iLIZIZ = WidgetUtils.LIZIZ(12, context2);
                Context context3 = c1877740yr3.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                final int iLIZIZ2 = WidgetUtils.LIZIZ(12, context3);
                textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new DrawableWrapper(drawable2, iLIZIZ, iLIZIZ2) { // from class: X.0yrU
                    public final int a;
                    public final int b;

                    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
                    public final int getIntrinsicHeight() {
                        return this.b;
                    }

                    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
                    public final int getIntrinsicWidth() {
                        return this.a;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(drawable2);
                        Intrinsics.checkNotNullParameter(drawable2, "drawable");
                        this.a = iLIZIZ;
                        this.b = iLIZIZ2;
                    }
                }, (Drawable) null);
            }
        } else {
            if (hasArrow$locallife_impl_release && (drawable = ContextCompat.getDrawable(c1877740yr3.getContext(), R.drawable.__res_0x7f084d81)) != null) {
                TextView textView2 = c1877740yr3.a;
                Context context4 = c1877740yr3.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                final int iLIZIZ3 = WidgetUtils.LIZIZ(12, context4);
                Context context5 = c1877740yr3.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                final int iLIZIZ4 = WidgetUtils.LIZIZ(12, context5);
                textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new DrawableWrapper(drawable, iLIZIZ3, iLIZIZ4) { // from class: X.0yrU
                    public final int a;
                    public final int b;

                    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
                    public final int getIntrinsicHeight() {
                        return this.b;
                    }

                    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
                    public final int getIntrinsicWidth() {
                        return this.a;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(drawable);
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        this.a = iLIZIZ3;
                        this.b = iLIZIZ4;
                    }
                }, (Drawable) null);
            }
            c1877740yr3.b.setVisibility(8);
        }
        if (subtitle$locallife_impl_release != null && !Intrinsics.areEqual(subtitle$locallife_impl_release, "")) {
            c1877740yr3.c.setVisibility(0);
            WidgetUtils.LJFF(subtitleFontSize$locallife_impl_release, WidgetUtils.LIZJ(subtitleColor), subtitleFontWeight$locallife_impl_release, c1877740yr3.c);
            View view = c1877740yr3.c;
            if (view instanceof TempoTextViewV2) {
                ((TempoTextViewV2) view).setText(subtitle$locallife_impl_release);
            } else if (view instanceof TextView) {
                ((TextView) view).setText(subtitle$locallife_impl_release);
                return c1877740yr3;
            }
            return c1877740yr3;
        }
        c1877740yr3.c.setVisibility(8);
        return c1877740yr3;
    }

    public final C1877750yr4 LJFF(String titlePartOne, String titlePartTwo, String str, String str2) {
        boolean z;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1877750yr4 c1877750yr4 = new C1877750yr4(this.B, context);
        int titleFontSize$locallife_impl_release = getTitleFontSize$locallife_impl_release();
        String titleColor$locallife_impl_release = getTitleColor$locallife_impl_release();
        int titleFontWeight$locallife_impl_release = getTitleFontWeight$locallife_impl_release();
        int subtitleFontSize$locallife_impl_release = getSubtitleFontSize$locallife_impl_release();
        String subtitleColor = getSubtitleColor$locallife_impl_release();
        int subtitleFontWeight$locallife_impl_release = getSubtitleFontWeight$locallife_impl_release();
        Intrinsics.checkNotNullParameter(titlePartOne, "titlePartOne");
        Intrinsics.checkNotNullParameter(titlePartTwo, "titlePartTwo");
        Intrinsics.checkNotNullParameter(subtitleColor, "subtitleColor");
        WidgetUtils.LJFF(titleFontSize$locallife_impl_release, WidgetUtils.LIZJ(titleColor$locallife_impl_release), titleFontWeight$locallife_impl_release, c1877750yr4.a);
        WidgetUtils.LJFF(titleFontSize$locallife_impl_release, WidgetUtils.LIZJ(titleColor$locallife_impl_release), titleFontWeight$locallife_impl_release, c1877750yr4.b);
        View view = c1877750yr4.a;
        if (view instanceof TempoTextViewV2) {
            ((TempoTextViewV2) view).setText(titlePartOne);
        } else if (view instanceof TextView) {
            ((TextView) view).setText(titlePartOne);
        }
        View view2 = c1877750yr4.b;
        if (view2 instanceof TempoTextViewV2) {
            ((TempoTextViewV2) view2).setText(titlePartTwo);
        } else if (view2 instanceof TextView) {
            ((TextView) view2).setText(titlePartTwo);
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && (str2 == null || str2.length() == 0)) {
            c1877750yr4.d.setVisibility(8);
            c1877750yr4.e.setVisibility(8);
        } else {
            if (str != null && str.length() != 0) {
                c1877750yr4.d.setVisibility(0);
                WidgetUtils.LJFF(subtitleFontSize$locallife_impl_release, WidgetUtils.LIZJ(subtitleColor), subtitleFontWeight$locallife_impl_release, c1877750yr4.d);
                View view3 = c1877750yr4.d;
                if (view3 instanceof TempoTextViewV2) {
                    ((TempoTextViewV2) view3).setText(str);
                } else if (view3 instanceof TextView) {
                    ((TextView) view3).setText(str);
                }
            } else {
                c1877750yr4.d.setVisibility(8);
            }
            if (str2 != null && str2.length() != 0) {
                c1877750yr4.e.setVisibility(0);
                WidgetUtils.LJFF(subtitleFontSize$locallife_impl_release, WidgetUtils.LIZJ(subtitleColor), subtitleFontWeight$locallife_impl_release, c1877750yr4.e);
                View view4 = c1877750yr4.e;
                if (view4 instanceof TempoTextViewV2) {
                    ((TempoTextViewV2) view4).setText(str2);
                    return c1877750yr4;
                }
                if (view4 instanceof TextView) {
                    ((TextView) view4).setText(str2);
                    return c1877750yr4;
                }
            } else {
                c1877750yr4.e.setVisibility(8);
                return c1877750yr4;
            }
        }
        return c1877750yr4;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C10792043v LJ(int r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            r9 = this;
            X.043v r2 = new X.043v
            android.content.Context r1 = r9.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1)
            int r7 = r9.getTitleFontSize$locallife_impl_release()
            java.lang.String r8 = r9.getTitleColor$locallife_impl_release()
            int r6 = r9.getTitleFontWeight$locallife_impl_release()
            int r4 = r9.getSubtitleFontSize$locallife_impl_release()
            java.lang.String r5 = r9.getSubtitleColor$locallife_impl_release()
            int r3 = r9.getSubtitleFontWeight$locallife_impl_release()
            java.lang.String r0 = "titlePartOne"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "subtitleColor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.widget.TextView r1 = r2.a
            int r0 = com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils.LIZJ(r8)
            com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils.LJFF(r7, r0, r6, r1)
            android.widget.TextView r1 = r2.b
            int r0 = com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils.LIZJ(r8)
            com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils.LJFF(r7, r0, r6, r1)
            android.widget.TextView r0 = r2.a
            r0.setText(r11)
            r7 = 0
            if (r12 == 0) goto Ld3
            int r0 = r12.length()
            if (r0 == 0) goto Ld3
            r0 = 0
        L51:
            r6 = 8
            if (r0 != 0) goto Lcd
            android.widget.TextView r0 = r2.b
            r0.setVisibility(r7)
            android.widget.TextView r0 = r2.b
            r0.setText(r12)
            android.widget.TextView r0 = r2.b
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.widget.LinearLayout$LayoutParams r1 = (android.widget.LinearLayout.LayoutParams) r1
            r1.width = r10
            android.widget.TextView r0 = r2.b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
            android.widget.TextView r0 = r2.a
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r1.width = r10
            android.widget.TextView r0 = r2.a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        L80:
            if (r13 == 0) goto L88
            int r0 = r13.length()
            if (r0 != 0) goto L92
        L88:
            if (r14 == 0) goto Ldc
            int r0 = r14.length()
            if (r0 == 0) goto Ldc
            if (r13 == 0) goto Lc7
        L92:
            int r0 = r13.length()
            if (r0 == 0) goto Lc7
            android.widget.TextView r0 = r2.c
            r0.setVisibility(r7)
            android.widget.TextView r1 = r2.c
            int r0 = com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils.LIZJ(r5)
            com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils.LJFF(r4, r0, r3, r1)
            android.widget.TextView r0 = r2.c
            r0.setText(r13)
        Lab:
            if (r14 == 0) goto Ld6
            int r0 = r14.length()
            if (r0 == 0) goto Ld6
            android.widget.TextView r0 = r2.d
            r0.setVisibility(r7)
            android.widget.TextView r1 = r2.d
            int r0 = com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils.LIZJ(r5)
            com.bytedance.locallife.host.poi.view.tempo.widget.WidgetUtils.LJFF(r4, r0, r3, r1)
            android.widget.TextView r0 = r2.d
            r0.setText(r14)
            return r2
        Lc7:
            android.widget.TextView r0 = r2.c
            r0.setVisibility(r6)
            goto Lab
        Lcd:
            android.widget.TextView r0 = r2.b
            r0.setVisibility(r6)
            goto L80
        Ld3:
            r0 = 1
            goto L51
        Ld6:
            android.widget.TextView r0 = r2.d
            r0.setVisibility(r6)
            return r2
        Ldc:
            android.widget.TextView r0 = r2.c
            r0.setVisibility(r6)
            android.widget.TextView r0 = r2.d
            r0.setVisibility(r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1877770yr6.LJ(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String):X.043v");
    }
}
