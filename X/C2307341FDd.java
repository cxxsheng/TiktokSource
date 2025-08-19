package X;

import android.util.Pair;
import com.bytedance.ies.effecteditor.swig.EEStdStringVector;
import com.bytedance.ies.effecteditor.swig.EffectEditorJni;
import com.bytedance.ies.effecteditor.swig.UIAnnotationAsset;
import com.bytedance.ies.effecteditor.swig.UIAnnotationBase;
import com.bytedance.ies.effecteditor.swig.UIAnnotationCache;
import com.bytedance.ies.effecteditor.swig.UIAnnotationCacheUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationCategory;
import com.bytedance.ies.effecteditor.swig.UIAnnotationCategoryPtrVector;
import com.bytedance.ies.effecteditor.swig.UIAnnotationChangedType;
import com.bytedance.ies.effecteditor.swig.UIAnnotationError;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.ies.effecteditor.swig.UIAnnotationOptionList;
import com.bytedance.ies.effecteditor.swig.UIAnnotationOptionListUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationParser;
import com.bytedance.ies.effecteditor.swig.UIAnnotationSlider;
import com.bytedance.ies.effecteditor.swig.UIAnnotationSliderUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationTextInput;
import com.bytedance.ies.effecteditor.swig.UIAnnotationTextInputUIMore;
import com.bytedance.ies.effecteditor.swig.UIAnnotationUIType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.1FDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307341FDd {
    public final UIAnnotationParser LIZ;
    public String LIZIZ;
    public String LIZJ;
    public C1FDZ<?, ?>[] LIZLLL;
    public Map<UIAnnotationChangedType, Object[]> LJ;
    public Map<UIAnnotationChangedType, Object[]> LJFF;
    public Map<UIAnnotationChangedType, Object[]> LJI;
    public C2307511FDu[] LJII;
    public Map<String, C2307511FDu> LJIIIIZZ;

    public C2307341FDd() {
        this.LIZ = new UIAnnotationParser();
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    public final Map<UIAnnotationChangedType, Object[]> LIZLLL() {
        Map<UIAnnotationChangedType, Object[]> map = this.LJI;
        if (map != null) {
            return map;
        }
        Map<UIAnnotationChangedType, Object[]> mapLIZ = LIZ(new C1FDL());
        synchronized (this) {
            Map<UIAnnotationChangedType, Object[]> map2 = this.LJI;
            if (map2 != null) {
                return map2;
            }
            this.LJI = mapLIZ;
            return mapLIZ;
        }
    }

    public final void LJI() {
        String str = this.LIZIZ;
        if (str != null && !str.equals(null)) {
            synchronized (this) {
                this.LIZIZ = null;
                this.LIZ.setLocalePath("");
            }
        }
    }

    public final void LIZIZ() {
        if (!this.LIZ.getHasAnnotationChanged()) {
            return;
        }
        Map<UIAnnotationChangedType, Object[]> mapLIZ = LIZ(new InterfaceC2307331FDc() { // from class: X.1FDa
            @Override // X.InterfaceC2307331FDc
            public final Pair LIZ(C1FDZ c1fdz) {
                return c1fdz.LIZIZ();
            }
        });
        Map<UIAnnotationChangedType, Object[]> mapLIZ2 = LIZ(new InterfaceC2307331FDc() { // from class: X.1FDb
            @Override // X.InterfaceC2307331FDc
            public final Pair LIZ(C1FDZ c1fdz) {
                return c1fdz.LIZ();
            }
        });
        synchronized (this) {
            if (!this.LIZ.getHasAnnotationChanged()) {
                return;
            }
            this.LJ = mapLIZ;
            this.LJFF = mapLIZ2;
            this.LIZ.markNoAnnotationChanged();
        }
    }

    public final UIAnnotationErrorCode LJ() {
        if (!this.LIZ.getStickerPathChanged()) {
            return UIAnnotationErrorCode.UIAnnotationErrorCode_None;
        }
        synchronized (this) {
            if (!this.LIZ.getStickerPathChanged()) {
                return UIAnnotationErrorCode.UIAnnotationErrorCode_None;
            }
            UIAnnotationError uIAnnotationError = new UIAnnotationError();
            this.LIZLLL = LJFF(uIAnnotationError);
            return uIAnnotationError.getErrorCode();
        }
    }

    static {
        synchronized (C2307341FDd.class) {
            C2307351FDe.LIZIZ(UIAnnotationUIType.UIAnnotationUIType_Asset, new InterfaceC2307361FDf() { // from class: X.1FDg
                @Override // X.InterfaceC2307361FDf
                public final C1FDZ LIZ(UIAnnotationBase uIAnnotationBase, C2307341FDd c2307341FDd) {
                    return new C1FDX(UIAnnotationAsset.dynamicCast(uIAnnotationBase), c2307341FDd);
                }
            });
            UIAnnotationAsset.injectUIAnnotation();
            C2307351FDe.LIZIZ(UIAnnotationUIType.UIAnnotationUIType_Slider, new InterfaceC2307361FDf() { // from class: X.1FDp
                @Override // X.InterfaceC2307361FDf
                public final C1FDZ LIZ(UIAnnotationBase uIAnnotationBase, C2307341FDd c2307341FDd) {
                    return new C1FDZ<AbstractC2307451FDo, UIAnnotationSlider>(UIAnnotationSlider.dynamicCast(uIAnnotationBase), c2307341FDd) { // from class: X.1FDm
                        @Override // X.C1FDZ
                        public final UIAnnotationErrorCode LIZLLL() {
                            U u = this.LIZIZ;
                            if (u == 0) {
                                return UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr;
                            }
                            return u.refreshAnnotationPreview();
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZ() {
                            T t2;
                            T t3 = this.LIZ;
                            if (t3 == 0 || ((AbstractC2307451FDo) t3).LIZ().equals(((AbstractC2307451FDo) this.LIZ).LIZIZ()) || (t2 = this.LIZ) == 0) {
                                return null;
                            }
                            return Pair.create(UIAnnotationChangedType.UIAnnotationChangedType_Number, ((AbstractC2307451FDo) t2).LIZ());
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZIZ() {
                            double originalValue;
                            T t2;
                            T t3 = this.LIZ;
                            if (t3 == 0) {
                                return null;
                            }
                            Double dLIZ = ((AbstractC2307451FDo) t3).LIZ();
                            T t4 = this.LIZ.LIZ;
                            if (t4 != 0) {
                                originalValue = ((UIAnnotationSliderUIMore) t4).getOriginalValue();
                            } else {
                                originalValue = 0.0d;
                            }
                            if (dLIZ.equals(Double.valueOf(originalValue)) || (t2 = this.LIZ) == 0) {
                                return null;
                            }
                            return Pair.create(UIAnnotationChangedType.UIAnnotationChangedType_Number, ((AbstractC2307451FDo) t2).LIZ());
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZJ() {
                            double originalValue;
                            T t2 = this.LIZ;
                            if (t2 != 0) {
                                Double dLIZIZ = ((AbstractC2307451FDo) t2).LIZIZ();
                                T t3 = this.LIZ.LIZ;
                                if (t3 != 0) {
                                    originalValue = ((UIAnnotationSliderUIMore) t3).getOriginalValue();
                                } else {
                                    originalValue = 0.0d;
                                }
                                if (!dLIZIZ.equals(Double.valueOf(originalValue))) {
                                    return Pair.create(UIAnnotationChangedType.UIAnnotationChangedType_Number, ((AbstractC2307451FDo) this.LIZ).LIZIZ());
                                }
                                return null;
                            }
                            return null;
                        }

                        {
                            super(uIAnnotationSlider, c2307341FDd);
                            if (uIAnnotationSlider == null) {
                                return;
                            }
                            final UIAnnotationSliderUIMore uIAnnotationSliderUIMoreDynamicCast = UIAnnotationSliderUIMore.dynamicCast(uIAnnotationSlider.getUIMore());
                            this.LIZ = new AbstractC2307451FDo(uIAnnotationSliderUIMoreDynamicCast) { // from class: X.1FDr
                            };
                        }
                    };
                }
            });
            UIAnnotationSlider.injectUIAnnotation();
            C2307351FDe.LIZIZ(UIAnnotationUIType.UIAnnotationUIType_TextInput, new InterfaceC2307361FDf() { // from class: X.1FDh
                @Override // X.InterfaceC2307361FDf
                public final C1FDZ LIZ(UIAnnotationBase uIAnnotationBase, C2307341FDd c2307341FDd) {
                    return new C1FDZ<C1FDO, UIAnnotationTextInput>(UIAnnotationTextInput.dynamicCast(uIAnnotationBase), c2307341FDd) { // from class: X.1FDY
                        @Override // X.C1FDZ
                        public final UIAnnotationErrorCode LIZLLL() {
                            U u = this.LIZIZ;
                            if (u == 0) {
                                return UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr;
                            }
                            return u.refreshAnnotationPreview();
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZ() {
                            String lastValue;
                            T t2;
                            T t3 = this.LIZ;
                            if (t3 == 0) {
                                return null;
                            }
                            String strLIZ = ((C1FDO) t3).LIZ();
                            T t4 = this.LIZ.LIZ;
                            if (t4 != 0) {
                                lastValue = ((UIAnnotationTextInputUIMore) t4).getLastValue();
                            } else {
                                lastValue = "";
                            }
                            if (strLIZ.equals(lastValue) || (t2 = this.LIZ) == 0) {
                                return null;
                            }
                            return Pair.create(UIAnnotationChangedType.UIAnnotationChangedType_Text, ((C1FDO) t2).LIZ());
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZIZ() {
                            String originalValue;
                            T t2;
                            T t3 = this.LIZ;
                            if (t3 == 0) {
                                return null;
                            }
                            String strLIZ = ((C1FDO) t3).LIZ();
                            T t4 = this.LIZ.LIZ;
                            if (t4 != 0) {
                                originalValue = ((UIAnnotationTextInputUIMore) t4).getOriginalValue();
                            } else {
                                originalValue = "";
                            }
                            if (strLIZ.equals(originalValue) || (t2 = this.LIZ) == 0) {
                                return null;
                            }
                            return Pair.create(UIAnnotationChangedType.UIAnnotationChangedType_Text, ((C1FDO) t2).LIZ());
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZJ() {
                            String lastValue;
                            String originalValue;
                            T t2 = this.LIZ;
                            if (t2 != 0) {
                                T t3 = t2.LIZ;
                                String lastValue2 = "";
                                if (t3 == 0) {
                                    lastValue = "";
                                } else {
                                    lastValue = ((UIAnnotationTextInputUIMore) t3).getLastValue();
                                }
                                T t4 = this.LIZ.LIZ;
                                if (t4 == 0) {
                                    originalValue = "";
                                } else {
                                    originalValue = ((UIAnnotationTextInputUIMore) t4).getOriginalValue();
                                }
                                if (!lastValue.equals(originalValue)) {
                                    UIAnnotationChangedType uIAnnotationChangedType = UIAnnotationChangedType.UIAnnotationChangedType_Text;
                                    T t5 = this.LIZ.LIZ;
                                    if (t5 != 0) {
                                        lastValue2 = ((UIAnnotationTextInputUIMore) t5).getLastValue();
                                    }
                                    return Pair.create(uIAnnotationChangedType, lastValue2);
                                }
                                return null;
                            }
                            return null;
                        }

                        {
                            super(uIAnnotationTextInput, c2307341FDd);
                            if (uIAnnotationTextInput == null) {
                                return;
                            }
                            final UIAnnotationTextInputUIMore uIAnnotationTextInputUIMoreDynamicCast = UIAnnotationTextInputUIMore.dynamicCast(uIAnnotationTextInput.getUIMore());
                            this.LIZ = new C1FDO(uIAnnotationTextInputUIMoreDynamicCast) { // from class: X.1FDR
                            };
                        }
                    };
                }
            });
            UIAnnotationTextInput.injectUIAnnotation();
            C2307351FDe.LIZIZ(UIAnnotationUIType.UIAnnotationUIType_OptionList, new InterfaceC2307361FDf() { // from class: X.1FDk
                @Override // X.InterfaceC2307361FDf
                public final C1FDZ LIZ(UIAnnotationBase uIAnnotationBase, final C2307341FDd c2307341FDd) {
                    final UIAnnotationOptionList uIAnnotationOptionListDynamicCast = UIAnnotationOptionList.dynamicCast(uIAnnotationBase);
                    return new C1FDZ<AbstractC2307441FDn, UIAnnotationOptionList>(uIAnnotationOptionListDynamicCast, c2307341FDd) { // from class: X.1FDl
                        @Override // X.C1FDZ
                        public final UIAnnotationErrorCode LIZLLL() {
                            U u = this.LIZIZ;
                            if (u == 0) {
                                return UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr;
                            }
                            return u.refreshAnnotationPreview();
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZ() {
                            T t2;
                            T t3 = this.LIZ;
                            if (t3 == 0 || Arrays.equals(((AbstractC2307441FDn) t3).LIZ(), ((AbstractC2307441FDn) this.LIZ).LIZIZ()) || (t2 = this.LIZ) == 0) {
                                return null;
                            }
                            return Pair.create(UIAnnotationChangedType.UIAnnotationChangedType_Option, ((AbstractC2307441FDn) t2).LIZ());
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZIZ() {
                            String[] strArr;
                            T t2;
                            T t3 = this.LIZ;
                            if (t3 == 0) {
                                return null;
                            }
                            String[] strArrLIZ = ((AbstractC2307441FDn) t3).LIZ();
                            T t4 = this.LIZ.LIZ;
                            if (t4 != 0) {
                                EEStdStringVector originalValue = ((UIAnnotationOptionListUIMore) t4).getOriginalValue();
                                strArr = new String[originalValue.size()];
                                originalValue.toArray(strArr);
                            } else {
                                strArr = new String[0];
                            }
                            if (Arrays.equals(strArrLIZ, strArr) || (t2 = this.LIZ) == 0) {
                                return null;
                            }
                            return Pair.create(UIAnnotationChangedType.UIAnnotationChangedType_Option, ((AbstractC2307441FDn) t2).LIZ());
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZJ() {
                            String[] strArr;
                            T t2 = this.LIZ;
                            if (t2 != 0) {
                                String[] strArrLIZIZ = ((AbstractC2307441FDn) t2).LIZIZ();
                                T t3 = this.LIZ.LIZ;
                                if (t3 != 0) {
                                    EEStdStringVector originalValue = ((UIAnnotationOptionListUIMore) t3).getOriginalValue();
                                    strArr = new String[originalValue.size()];
                                    originalValue.toArray(strArr);
                                } else {
                                    strArr = new String[0];
                                }
                                if (!Arrays.equals(strArrLIZIZ, strArr)) {
                                    return Pair.create(UIAnnotationChangedType.UIAnnotationChangedType_Option, ((AbstractC2307441FDn) this.LIZ).LIZIZ());
                                }
                                return null;
                            }
                            return null;
                        }

                        {
                            super(uIAnnotationOptionListDynamicCast, c2307341FDd);
                            if (uIAnnotationOptionListDynamicCast == null) {
                                return;
                            }
                            final UIAnnotationOptionListUIMore uIAnnotationOptionListUIMoreDynamicCast = UIAnnotationOptionListUIMore.dynamicCast(uIAnnotationOptionListDynamicCast.getUIMore());
                            this.LIZ = new AbstractC2307441FDn(uIAnnotationOptionListUIMoreDynamicCast) { // from class: X.1FDq
                            };
                        }
                    };
                }
            });
            UIAnnotationOptionList.injectUIAnnotation();
            C2307351FDe.LIZIZ(UIAnnotationUIType.UIAnnotationUIType_Cache, new InterfaceC2307361FDf() { // from class: X.1FDi
                @Override // X.InterfaceC2307361FDf
                public final C1FDZ LIZ(UIAnnotationBase uIAnnotationBase, final C2307341FDd c2307341FDd) {
                    final UIAnnotationCache uIAnnotationCacheDynamicCast = UIAnnotationCache.dynamicCast(uIAnnotationBase);
                    return new C1FDZ<AbstractC2307491FDs, UIAnnotationCache>(uIAnnotationCacheDynamicCast, c2307341FDd) { // from class: X.1FDj
                        @Override // X.C1FDZ
                        public final UIAnnotationErrorCode LIZLLL() {
                            U u = this.LIZIZ;
                            if (u == 0) {
                                return UIAnnotationErrorCode.UIAnnotationErrorCode_NullPtr;
                            }
                            return u.refreshAnnotationPreview();
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZ() {
                            String currentValue;
                            String lastValue;
                            T t2;
                            T t3 = this.LIZ;
                            if (t3 == 0) {
                                return null;
                            }
                            T t4 = t3.LIZ;
                            String currentValue2 = "";
                            if (t4 == 0) {
                                currentValue = "";
                            } else {
                                currentValue = ((UIAnnotationCacheUIMore) t4).getCurrentValue();
                            }
                            T t5 = this.LIZ.LIZ;
                            if (t5 == 0) {
                                lastValue = "";
                            } else {
                                lastValue = ((UIAnnotationCacheUIMore) t5).getLastValue();
                            }
                            if (currentValue.equals(lastValue) || (t2 = this.LIZ) == 0) {
                                return null;
                            }
                            UIAnnotationChangedType uIAnnotationChangedType = UIAnnotationChangedType.UIAnnotationChangedType_Cache;
                            T t6 = t2.LIZ;
                            if (t6 != 0) {
                                currentValue2 = ((UIAnnotationCacheUIMore) t6).getCurrentValue();
                            }
                            return Pair.create(uIAnnotationChangedType, currentValue2);
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZIZ() {
                            String currentValue;
                            String originalValue;
                            T t2;
                            T t3 = this.LIZ;
                            if (t3 == 0) {
                                return null;
                            }
                            T t4 = t3.LIZ;
                            String currentValue2 = "";
                            if (t4 == 0) {
                                currentValue = "";
                            } else {
                                currentValue = ((UIAnnotationCacheUIMore) t4).getCurrentValue();
                            }
                            T t5 = this.LIZ.LIZ;
                            if (t5 == 0) {
                                originalValue = "";
                            } else {
                                originalValue = ((UIAnnotationCacheUIMore) t5).getOriginalValue();
                            }
                            if (currentValue.equals(originalValue) || (t2 = this.LIZ) == 0) {
                                return null;
                            }
                            UIAnnotationChangedType uIAnnotationChangedType = UIAnnotationChangedType.UIAnnotationChangedType_Cache;
                            T t6 = t2.LIZ;
                            if (t6 != 0) {
                                currentValue2 = ((UIAnnotationCacheUIMore) t6).getCurrentValue();
                            }
                            return Pair.create(uIAnnotationChangedType, currentValue2);
                        }

                        @Override // X.C1FDZ
                        public final Pair<UIAnnotationChangedType, Object> LIZJ() {
                            String lastValue;
                            String originalValue;
                            T t2 = this.LIZ;
                            if (t2 != 0) {
                                T t3 = t2.LIZ;
                                String lastValue2 = "";
                                if (t3 == 0) {
                                    lastValue = "";
                                } else {
                                    lastValue = ((UIAnnotationCacheUIMore) t3).getLastValue();
                                }
                                T t4 = this.LIZ.LIZ;
                                if (t4 == 0) {
                                    originalValue = "";
                                } else {
                                    originalValue = ((UIAnnotationCacheUIMore) t4).getOriginalValue();
                                }
                                if (!lastValue.equals(originalValue)) {
                                    UIAnnotationChangedType uIAnnotationChangedType = UIAnnotationChangedType.UIAnnotationChangedType_Cache;
                                    T t5 = this.LIZ.LIZ;
                                    if (t5 != 0) {
                                        lastValue2 = ((UIAnnotationCacheUIMore) t5).getLastValue();
                                    }
                                    return Pair.create(uIAnnotationChangedType, lastValue2);
                                }
                                return null;
                            }
                            return null;
                        }

                        {
                            super(uIAnnotationCacheDynamicCast, c2307341FDd);
                            if (uIAnnotationCacheDynamicCast == null) {
                                return;
                            }
                            final UIAnnotationCacheUIMore uIAnnotationCacheUIMoreDynamicCast = UIAnnotationCacheUIMore.dynamicCast(uIAnnotationCacheDynamicCast.getUIMore());
                            this.LIZ = new AbstractC2307491FDs(uIAnnotationCacheUIMoreDynamicCast) { // from class: X.1FDt
                            };
                        }
                    };
                }
            });
            UIAnnotationCache.injectUIAnnotation();
        }
    }

    public C2307341FDd(String str) {
        this();
        String str2 = this.LIZJ;
        if (str2 != null ? !str2.equals(str) : str != null) {
            synchronized (this) {
                this.LIZJ = str;
                this.LIZ.setStickerPath(str == null ? "" : str);
            }
        }
        LJI();
    }

    public final C1FDZ<?, ?>[] LIZJ(UIAnnotationUIType uIAnnotationUIType) {
        UIAnnotationUIType uIType;
        C1FDZ<?, ?>[] c1fdzArr = this.LIZLLL;
        if (c1fdzArr == null || c1fdzArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.LIZLLL.length);
        for (C1FDZ<?, ?> c1fdz : this.LIZLLL) {
            U u = c1fdz.LIZIZ;
            if (u != 0) {
                uIType = u.getUIType();
            } else {
                uIType = UIAnnotationUIType.UIAnnotationUIType_Unknown;
            }
            if (uIType == uIAnnotationUIType) {
                arrayList.add(c1fdz);
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        C1FDZ<?, ?>[] c1fdzArr2 = new C1FDZ[arrayList.size()];
        arrayList.toArray(c1fdzArr2);
        return c1fdzArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<com.bytedance.ies.effecteditor.swig.UIAnnotationChangedType, java.lang.Object[]> LIZ(X.InterfaceC2307331FDc r10) {
        /*
            r9 = this;
            X.1FDZ<?, ?>[] r0 = r9.LIZLLL
            if (r0 == 0) goto L60
            int r0 = r0.length
            if (r0 == 0) goto L60
            java.util.HashMap r5 = new java.util.HashMap
            r6 = 0
            r5.<init>(r6)
            X.1FDZ<?, ?>[] r4 = r9.LIZLLL
            int r3 = r4.length
            r2 = 0
        L11:
            if (r2 >= r3) goto L59
            r1 = r4[r2]
            android.util.Pair r8 = r10.LIZ(r1)
            if (r8 == 0) goto L50
            java.lang.Object r0 = r8.first
            java.lang.Object r0 = r5.get(r0)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            if (r0 != 0) goto L27
            java.lang.Object[] r0 = new java.lang.Object[r6]
        L27:
            java.util.ArrayList r7 = new java.util.ArrayList
            java.util.List r0 = java.util.Arrays.asList(r0)
            r7.<init>(r0)
            boolean r0 = r1 instanceof X.C1FDX
            if (r0 == 0) goto L53
            java.lang.Object r1 = r8.first
            com.bytedance.ies.effecteditor.swig.UIAnnotationChangedType r0 = com.bytedance.ies.effecteditor.swig.UIAnnotationChangedType.UIAnnotationChangedType_Sequence
            if (r1 == r0) goto L53
            java.lang.Object r1 = r8.second
            boolean r0 = r1 instanceof java.lang.String[]
            if (r0 == 0) goto L53
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.util.Collections.addAll(r7, r1)
        L45:
            java.lang.Object r1 = r8.first
            java.lang.Object[] r0 = new java.lang.Object[r6]
            java.lang.Object[] r0 = r7.toArray(r0)
            r5.put(r1, r0)
        L50:
            int r2 = r2 + 1
            goto L11
        L53:
            java.lang.Object r0 = r8.second
            r7.add(r0)
            goto L45
        L59:
            int r0 = r5.size()
            if (r0 <= 0) goto L60
            return r5
        L60:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2307341FDd.LIZ(X.1FDc):java.util.Map");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1FDZ<?, ?>[] LJFF(UIAnnotationError uIAnnotationError) {
        InterfaceC2307361FDf interfaceC2307361FDf;
        C1FDZ<?, ?> c1fdzLIZ;
        this.LJII = null;
        this.LJIIIIZZ = null;
        int size = this.LIZ.getUIAnnotationVector(uIAnnotationError).size();
        UIAnnotationBase[] uIAnnotationBaseArr = new UIAnnotationBase[size];
        this.LIZ.getUIAnnotationVector(uIAnnotationError).toArray(uIAnnotationBaseArr);
        if (uIAnnotationError.getErrorCode() != UIAnnotationErrorCode.UIAnnotationErrorCode_None || size == 0) {
            return null;
        }
        UIAnnotationCategoryPtrVector uIAnnotationCategoryVector = this.LIZ.getUIAnnotationCategoryVector();
        if (uIAnnotationCategoryVector.size() > 0) {
            this.LJII = new C2307511FDu[uIAnnotationCategoryVector.size()];
            this.LJIIIIZZ = new HashMap();
            for (int i = 0; i < uIAnnotationCategoryVector.size(); i++) {
                UIAnnotationCategory uIAnnotationCategory = uIAnnotationCategoryVector.get(i);
                final String name = uIAnnotationCategory.getName();
                uIAnnotationCategory.getIconPath();
                Object obj = new Object(name) { // from class: X.1FDu
                };
                this.LJII[i] = obj;
                ((HashMap) this.LJIIIIZZ).put(name, obj);
            }
        }
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            UIAnnotationBase uIAnnotationBase = uIAnnotationBaseArr[i2];
            if (uIAnnotationBase != null) {
                UIAnnotationUIType uIType = uIAnnotationBase.getUIType();
                if (((HashMap) C2307351FDe.LIZ().LIZ).containsKey(uIType) && (interfaceC2307361FDf = (InterfaceC2307361FDf) ((HashMap) C2307351FDe.LIZ().LIZ).get(uIType)) != null && (c1fdzLIZ = interfaceC2307361FDf.LIZ(uIAnnotationBase, this)) != null) {
                    if (c1fdzLIZ instanceof C1FDX) {
                        C1FDX c1fdx = (C1FDX) c1fdzLIZ;
                        String str = this.LIZJ;
                        synchronized (c1fdx) {
                            if (str == null) {
                                str = "";
                            }
                            c1fdx.LIZJ = str;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Assets_");
                            sb.append(UUID.randomUUID().toString());
                            c1fdx.LJ = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(c1fdx.LIZJ);
                            String str2 = C21759719z6.LIZ;
                            sb2.append(str2);
                            sb2.append(EffectEditorJni.kUIAnnotationAssetFirstPathInSticker());
                            sb2.append(str2);
                            sb2.append(c1fdx.LJ);
                            String strRelease = StringBuilderCache.release(sb2);
                            c1fdx.LIZLLL = strRelease;
                            C21759719z6.LIZIZ(strRelease);
                        }
                    }
                    arrayList.add(c1fdzLIZ);
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        C1FDZ<?, ?>[] c1fdzArr = new C1FDZ[arrayList.size()];
        arrayList.toArray(c1fdzArr);
        return c1fdzArr;
    }
}
