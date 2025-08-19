package X;

import O.O;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: X.1Hji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2370271Hji extends C2370261Hjh {
    public boolean mMutated;
    public C2370291Hjk mStateListState;

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    public C2370291Hjk getStateListState() {
        return this.mStateListState;
    }

    public C2370271Hji() {
        this(null, null);
    }

    @Override // X.C2370261Hjh
    public void clearMutated() {
        super.clearMutated();
        this.mMutated = false;
    }

    public int getStateCount() {
        return this.mStateListState.LJII;
    }

    @Override // X.C2370261Hjh
    public C2370291Hjk cloneConstantState() {
        return new C2370291Hjk(this.mStateListState, this, null);
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.mMutated) {
            super.mutate();
            if (this == this) {
                this.mStateListState.LJ();
                this.mMutated = true;
            }
        }
        return this;
    }

    public Drawable getStateDrawable(int i) {
        return this.mStateListState.LIZLLL(i);
    }

    public int getStateDrawableIndex(int[] iArr) {
        return this.mStateListState.LJFF(iArr);
    }

    public int[] getStateSet(int i) {
        return this.mStateListState.LJJIJIIJIL[i];
    }

    public C2370271Hji(C2370291Hjk c2370291Hjk) {
        if (c2370291Hjk != null) {
            setConstantState(c2370291Hjk);
        }
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // X.C2370261Hjh
    public void setConstantState(AbstractC2370281Hjj abstractC2370281Hjj) {
        super.setConstantState(abstractC2370281Hjj);
        if (abstractC2370281Hjj instanceof C2370291Hjk) {
            this.mStateListState = (C2370291Hjk) abstractC2370281Hjj;
        }
    }

    @Override // X.C2370261Hjh, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iLJFF = this.mStateListState.LJFF(iArr);
        if (iLJFF < 0) {
            iLJFF = this.mStateListState.LJFF(StateSet.WILD_CARD);
        }
        if (!selectDrawable(iLJFF) && !zOnStateChange) {
            return false;
        }
        return true;
    }

    private void updateStateFromTypedArray(TypedArray typedArray) {
        C2370291Hjk c2370291Hjk = this.mStateListState;
        c2370291Hjk.LIZLLL |= typedArray.getChangingConfigurations();
        c2370291Hjk.LJIIIIZZ = typedArray.getBoolean(2, c2370291Hjk.LJIIIIZZ);
        c2370291Hjk.LJIIJJI = typedArray.getBoolean(3, c2370291Hjk.LJIIJJI);
        c2370291Hjk.LJJIFFI = typedArray.getInt(4, c2370291Hjk.LJJIFFI);
        c2370291Hjk.LJJII = typedArray.getInt(5, c2370291Hjk.LJJII);
        c2370291Hjk.LJJ = typedArray.getBoolean(0, c2370291Hjk.LJJ);
    }

    public int[] extractStateSet(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i = 0;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i2);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i3 = i + 1;
                if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i] = attributeNameResource;
                i = i3;
            }
        }
        return StateSet.trimStateSet(iArr, i);
    }

    public C2370271Hji(C2370291Hjk c2370291Hjk, Resources resources) {
        setConstantState(new C2370291Hjk(c2370291Hjk, this, resources));
        onStateChange(getState());
    }

    public void addState(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            C2370291Hjk c2370291Hjk = this.mStateListState;
            c2370291Hjk.LJJIJIIJIL[c2370291Hjk.LIZ(drawable)] = iArr;
            onStateChange(getState());
        }
    }

    public void inflate(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayLJII = C2232091CHs.LJII(resources, theme, attributeSet, new int[]{R.attr.dither, R.attr.visible, R.attr.variablePadding, R.attr.constantSize, R.attr.enterFadeDuration, R.attr.exitFadeDuration});
        setVisible(typedArrayLJII.getBoolean(1, true), true);
        updateStateFromTypedArray(typedArrayLJII);
        updateDensity(resources);
        typedArrayLJII.recycle();
        inflateChildElements(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    private void inflateChildElements(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawableCreateFromXmlInner;
        int next;
        C2370291Hjk c2370291Hjk = this.mStateListState;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 != 1) {
                int depth2 = xmlPullParser.getDepth();
                if (depth2 >= depth || next2 != 3) {
                    if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                        TypedArray typedArrayLJII = C2232091CHs.LJII(resources, theme, attributeSet, new int[]{R.attr.drawable});
                        int resourceId = typedArrayLJII.getResourceId(0, -1);
                        if (resourceId > 0) {
                            drawableCreateFromXmlInner = C1CII.LIZLLL().LJFF(context, resourceId);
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
                                drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                            } else {
                                new StringBuilder();
                                throw new XmlPullParserException(O.C(xmlPullParser.getPositionDescription(), ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"));
                            }
                        }
                        c2370291Hjk.LJJIJIIJIL[c2370291Hjk.LIZ(drawableCreateFromXmlInner)] = iArrExtractStateSet;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
