package androidx.appcompat.graphics.drawable;

import O.O;
import X.AbstractC2370251Hjg;
import X.AbstractC2370281Hjj;
import X.C1CI9;
import X.C1CII;
import X.C2232091CHs;
import X.C2370231Hje;
import X.C2370271Hji;
import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes49.dex */
public class AnimatedStateListDrawableCompat extends C2370271Hji {
    public static final String LOGTAG = "AnimatedStateListDrawableCompat";
    public boolean mMutated;
    public C2370231Hje mState;
    public AbstractC2370251Hjg mTransition;
    public int mTransitionFromIndex;
    public int mTransitionToIndex;

    @Override // X.C2370271Hji, X.C2370261Hjh, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    public AnimatedStateListDrawableCompat() {
        this(null, null);
    }

    private void init() {
        onStateChange(getState());
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean canApplyTheme() {
        return super.canApplyTheme();
    }

    @Override // X.C2370271Hji, X.C2370261Hjh
    public void clearMutated() {
        super.clearMutated();
        this.mMutated = false;
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getChangingConfigurations() {
        return super.getChangingConfigurations();
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicHeight() {
        return super.getIntrinsicHeight();
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getIntrinsicWidth() {
        return super.getIntrinsicWidth();
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // X.C2370271Hji, X.C2370261Hjh
    public C2370231Hje cloneConstantState() {
        return new C2370231Hje(this.mState, this, null);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        AbstractC2370251Hjg abstractC2370251Hjg = this.mTransition;
        if (abstractC2370251Hjg != null) {
            abstractC2370251Hjg.LIZLLL();
            this.mTransition = null;
            selectDrawable(this.mTransitionToIndex);
            this.mTransitionToIndex = -1;
            this.mTransitionFromIndex = -1;
        }
    }

    @Override // X.C2370271Hji, X.C2370261Hjh, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.mMutated) {
            super.mutate();
            if (this == this) {
                this.mState.LJ();
                this.mMutated = true;
            }
        }
        return this;
    }

    @Override // X.C2370271Hji, X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getHotspotBounds(Rect rect) {
        super.getHotspotBounds(rect);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void getOutline(Outline outline) {
        super.getOutline(outline);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z) {
        super.setAutoMirrored(z);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setDither(boolean z) {
        super.setDither(z);
    }

    @Override // X.C2370261Hjh
    public /* bridge */ /* synthetic */ void setEnterFadeDuration(int i) {
        super.setEnterFadeDuration(i);
    }

    @Override // X.C2370261Hjh
    public /* bridge */ /* synthetic */ void setExitFadeDuration(int i) {
        super.setExitFadeDuration(i);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTintMode(PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean onLayoutDirectionChanged(int i) {
        return super.onLayoutDirectionChanged(i);
    }

    @Override // X.C2370271Hji, X.C2370261Hjh
    public void setConstantState(AbstractC2370281Hjj abstractC2370281Hjj) {
        super.setConstantState(abstractC2370281Hjj);
        if (abstractC2370281Hjj instanceof C2370231Hje) {
            this.mState = (C2370231Hje) abstractC2370281Hjj;
        }
    }

    private void updateStateFromTypedArray(TypedArray typedArray) {
        C2370231Hje c2370231Hje = this.mState;
        c2370231Hje.LIZLLL |= typedArray.getChangingConfigurations();
        c2370231Hje.LJIIIIZZ = typedArray.getBoolean(2, c2370231Hje.LJIIIIZZ);
        c2370231Hje.LJIIJJI = typedArray.getBoolean(3, c2370231Hje.LJIIJJI);
        c2370231Hje.LJJIFFI = typedArray.getInt(4, c2370231Hje.LJJIFFI);
        c2370231Hje.LJJII = typedArray.getInt(5, c2370231Hje.LJJII);
        setDither(typedArray.getBoolean(0, c2370231Hje.LJJ));
    }

    @Override // X.C2370271Hji, X.C2370261Hjh, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        C2370231Hje c2370231Hje = this.mState;
        int iLJFF = c2370231Hje.LJFF(iArr);
        if (iLJFF < 0) {
            iLJFF = c2370231Hje.LJFF(StateSet.WILD_CARD);
        }
        if (iLJFF != getCurrentIndex() && (selectTransition(iLJFF) || selectDrawable(iLJFF))) {
            z = true;
        } else {
            z = false;
        }
        Drawable current = getCurrent();
        if (current != null) {
            return z | current.setState(iArr);
        }
        return z;
    }

    private boolean selectTransition(int i) {
        int currentIndex;
        int iIntValue;
        int iIntValue2;
        final boolean z;
        AbstractC2370251Hjg abstractC2370251Hjg;
        AbstractC2370251Hjg abstractC2370251Hjg2 = this.mTransition;
        if (abstractC2370251Hjg2 != null) {
            if (i == this.mTransitionToIndex) {
                return true;
            }
            if (i == this.mTransitionFromIndex && abstractC2370251Hjg2.LIZ()) {
                abstractC2370251Hjg2.LIZIZ();
                this.mTransitionToIndex = this.mTransitionFromIndex;
                this.mTransitionFromIndex = i;
                return true;
            }
            currentIndex = this.mTransitionToIndex;
            abstractC2370251Hjg2.LIZLLL();
        } else {
            currentIndex = getCurrentIndex();
        }
        this.mTransition = null;
        this.mTransitionFromIndex = -1;
        this.mTransitionToIndex = -1;
        C2370231Hje c2370231Hje = this.mState;
        final boolean z2 = false;
        if (currentIndex < 0) {
            c2370231Hje.getClass();
            iIntValue = 0;
        } else {
            iIntValue = c2370231Hje.LJJIJL.get(currentIndex, 0).intValue();
        }
        if (i >= 0 && (iIntValue2 = c2370231Hje.LJJIJL.get(i, 0).intValue()) != 0 && iIntValue != 0) {
            long j = iIntValue2 | (iIntValue << 32);
            int iLongValue = (int) c2370231Hje.LJJIJIL.get(j, -1L).longValue();
            if (iLongValue < 0) {
                return false;
            }
            if ((c2370231Hje.LJJIJIL.get(j, -1L).longValue() & 8589934592L) != 0) {
                z = true;
            } else {
                z = false;
            }
            selectDrawable(iLongValue);
            Object current = getCurrent();
            if (current instanceof AnimationDrawable) {
                if ((c2370231Hje.LJJIJIL.get(j, -1L).longValue() & 4294967296L) != 0) {
                    z2 = true;
                }
                final AnimationDrawable animationDrawable = (AnimationDrawable) current;
                abstractC2370251Hjg = new AbstractC2370251Hjg(animationDrawable, z2, z) { // from class: X.0X18
                    public final ObjectAnimator LIZ;
                    public final boolean LIZIZ;

                    @Override // X.AbstractC2370251Hjg
                    public final boolean LIZ() {
                        return this.LIZIZ;
                    }

                    @Override // X.AbstractC2370251Hjg
                    public final void LIZIZ() {
                        this.LIZ.reverse();
                    }

                    @Override // X.AbstractC2370251Hjg
                    public final void LIZJ() {
                        this.LIZ.start();
                    }

                    @Override // X.AbstractC2370251Hjg
                    public final void LIZLLL() {
                        this.LIZ.cancel();
                    }

                    {
                        int i2;
                        int i3;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        if (z2) {
                            i2 = numberOfFrames - 1;
                        } else {
                            i2 = 0;
                        }
                        if (z2) {
                            i3 = 0;
                        } else {
                            i3 = numberOfFrames - 1;
                        }
                        C0X17 c0x17 = new C0X17(animationDrawable, z2);
                        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i2, i3);
                        objectAnimatorOfInt.setAutoCancel(true);
                        objectAnimatorOfInt.setDuration(c0x17.LIZJ);
                        objectAnimatorOfInt.setInterpolator(c0x17);
                        this.LIZIZ = z;
                        this.LIZ = objectAnimatorOfInt;
                    }
                };
            } else if (current instanceof C1CI9) {
                final C1CI9 c1ci9 = (C1CI9) current;
                abstractC2370251Hjg = new AbstractC2370251Hjg(c1ci9) { // from class: X.0XVM
                    public final C1CI9 LIZ;

                    @Override // X.AbstractC2370251Hjg
                    public final void LIZJ() {
                        this.LIZ.start();
                    }

                    @Override // X.AbstractC2370251Hjg
                    public final void LIZLLL() {
                        this.LIZ.stop();
                    }

                    {
                        this.LIZ = c1ci9;
                    }
                };
            } else if (current instanceof Animatable) {
                final Animatable animatable = (Animatable) current;
                abstractC2370251Hjg = new AbstractC2370251Hjg(animatable) { // from class: X.1Hjf
                    public final Animatable LIZ;

                    @Override // X.AbstractC2370251Hjg
                    public final void LIZJ() {
                        this.LIZ.start();
                    }

                    @Override // X.AbstractC2370251Hjg
                    public final void LIZLLL() {
                        this.LIZ.stop();
                    }

                    {
                        this.LIZ = animatable;
                    }
                };
            }
            abstractC2370251Hjg.LIZJ();
            this.mTransition = abstractC2370251Hjg;
            this.mTransitionFromIndex = currentIndex;
            this.mTransitionToIndex = i;
            return true;
        }
        return false;
    }

    @Override // X.C2370271Hji
    public /* bridge */ /* synthetic */ void addState(int[] iArr, Drawable drawable) {
        super.addState(iArr, drawable);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        super.unscheduleDrawable(drawable, runnable);
    }

    public AnimatedStateListDrawableCompat(C2370231Hje c2370231Hje, Resources resources) {
        super(null);
        this.mTransitionToIndex = -1;
        this.mTransitionFromIndex = -1;
        setConstantState(new C2370231Hje(c2370231Hje, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        AbstractC2370251Hjg abstractC2370251Hjg = this.mTransition;
        if (abstractC2370251Hjg != null && (visible || z2)) {
            if (z) {
                abstractC2370251Hjg.LIZJ();
            } else {
                jumpToCurrentState();
                return visible;
            }
        }
        return visible;
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable.Callback
    public /* bridge */ /* synthetic */ void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        super.scheduleDrawable(drawable, runnable, j);
    }

    public static AnimatedStateListDrawableCompat create(Context context, int i, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        try {
            Resources resources = context.getResources();
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    return createFromXmlInner(context, resources, xml, attributeSetAsAttributeSet, theme);
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    public void addState(int[] iArr, Drawable drawable, int i) {
        if (drawable != null) {
            C2370231Hje c2370231Hje = this.mState;
            int iLIZ = c2370231Hje.LIZ(drawable);
            c2370231Hje.LJJIJIIJIL[iLIZ] = iArr;
            c2370231Hje.LJJIJL.put(iLIZ, Integer.valueOf(i));
            onStateChange(getState());
            return;
        }
        throw new IllegalArgumentException("Drawable must not be null");
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    public <T extends Drawable & Animatable> void addTransition(int i, int i2, T t2, boolean z) {
        if (t2 != null) {
            this.mState.LJI(i, i2, t2, z);
            return;
        }
        throw new IllegalArgumentException("Transition drawable must not be null");
    }

    public static AnimatedStateListDrawableCompat createFromXmlInner(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            AnimatedStateListDrawableCompat animatedStateListDrawableCompat = new AnimatedStateListDrawableCompat();
            animatedStateListDrawableCompat.inflate(context, resources, xmlPullParser, attributeSet, theme);
            return animatedStateListDrawableCompat;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(xmlPullParser.getPositionDescription());
        sb.append(": invalid animated-selector tag ");
        sb.append(name);
        throw new XmlPullParserException(StringBuilderCache.release(sb));
    }

    private void inflateChildElements(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 >= depth || next != 3) {
                    if (next == 2 && depth2 <= depth) {
                        if (xmlPullParser.getName().equals("item")) {
                            parseItem(context, resources, xmlPullParser, attributeSet, theme);
                        } else if (xmlPullParser.getName().equals("transition")) {
                            parseTransition(context, resources, xmlPullParser, attributeSet, theme);
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // X.C2370271Hji
    public void inflate(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        TypedArray typedArrayLJII = C2232091CHs.LJII(resources, theme, attributeSet, new int[]{R.attr.dither, R.attr.visible, R.attr.variablePadding, R.attr.constantSize, R.attr.enterFadeDuration, R.attr.exitFadeDuration});
        setVisible(typedArrayLJII.getBoolean(1, true), true);
        updateStateFromTypedArray(typedArrayLJII);
        updateDensity(resources);
        typedArrayLJII.recycle();
        inflateChildElements(context, resources, xmlPullParser, attributeSet, theme);
        init();
    }

    private int parseItem(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawableCreateFromXmlInner;
        int next;
        TypedArray typedArrayLJII = C2232091CHs.LJII(resources, theme, attributeSet, new int[]{R.attr.id, R.attr.drawable});
        int resourceId = typedArrayLJII.getResourceId(0, 0);
        int resourceId2 = typedArrayLJII.getResourceId(1, -1);
        if (resourceId2 > 0) {
            drawableCreateFromXmlInner = C1CII.LIZLLL().LJFF(context, resourceId2);
        } else {
            drawableCreateFromXmlInner = null;
        }
        typedArrayLJII.recycle();
        int[] iArrExtractStateSet = extractStateSet(attributeSet);
        if (drawableCreateFromXmlInner == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next == 2) {
                if (xmlPullParser.getName().equals("vector")) {
                    drawableCreateFromXmlInner = new VectorDrawableCompat();
                    drawableCreateFromXmlInner.inflate(resources, xmlPullParser, attributeSet, theme);
                } else {
                    drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                    if (drawableCreateFromXmlInner == null) {
                        new StringBuilder();
                        throw new XmlPullParserException(O.C(xmlPullParser.getPositionDescription(), ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"));
                    }
                }
            } else {
                new StringBuilder();
                throw new XmlPullParserException(O.C(xmlPullParser.getPositionDescription(), ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"));
            }
        }
        C2370231Hje c2370231Hje = this.mState;
        int iLIZ = c2370231Hje.LIZ(drawableCreateFromXmlInner);
        c2370231Hje.LJJIJIIJIL[iLIZ] = iArrExtractStateSet;
        c2370231Hje.LJJIJL.put(iLIZ, Integer.valueOf(resourceId));
        return iLIZ;
    }

    private int parseTransition(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        Drawable drawableCreateFromXmlInner;
        int next;
        TypedArray typedArrayLJII = C2232091CHs.LJII(resources, theme, attributeSet, new int[]{R.attr.drawable, R.attr.toId, R.attr.fromId, R.attr.reversible});
        int resourceId = typedArrayLJII.getResourceId(2, -1);
        int resourceId2 = typedArrayLJII.getResourceId(1, -1);
        int resourceId3 = typedArrayLJII.getResourceId(0, -1);
        if (resourceId3 > 0) {
            drawableCreateFromXmlInner = C1CII.LIZLLL().LJFF(context, resourceId3);
        } else {
            drawableCreateFromXmlInner = null;
        }
        boolean z = typedArrayLJII.getBoolean(3, false);
        typedArrayLJII.recycle();
        if (drawableCreateFromXmlInner == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next == 2) {
                if (xmlPullParser.getName().equals("animated-vector")) {
                    drawableCreateFromXmlInner = new C1CI9(context);
                    drawableCreateFromXmlInner.inflate(resources, xmlPullParser, attributeSet, theme);
                } else {
                    drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                    if (drawableCreateFromXmlInner == null) {
                        new StringBuilder();
                        throw new XmlPullParserException(O.C(xmlPullParser.getPositionDescription(), ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"));
                    }
                }
            } else {
                new StringBuilder();
                throw new XmlPullParserException(O.C(xmlPullParser.getPositionDescription(), ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"));
            }
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.mState.LJI(resourceId, resourceId2, drawableCreateFromXmlInner, z);
        }
        new StringBuilder();
        throw new XmlPullParserException(O.C(xmlPullParser.getPositionDescription(), ": <transition> tag requires 'fromId' & 'toId' attributes"));
    }
}
