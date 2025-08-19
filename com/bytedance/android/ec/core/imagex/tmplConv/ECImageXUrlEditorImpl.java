package com.bytedance.android.ec.core.imagex.tmplConv;

import X.AbstractC1886410z52;
import X.C1886380z4z;
import X.C1886530z5E;
import X.C1886570z5I;
import X.C404190FmI;
import X.InterfaceC1884740z2L;
import X.InterfaceC1886480z59;
import X.InterfaceC404300FmT;
import X.InterfaceC974100bLZ;
import com.bytedance.android.ec.core.imagex.common.ImageUrlParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes32.dex */
public final class ECImageXUrlEditorImpl extends AbstractC1886410z52 {
    public final C1886380z4z LIZIZ;
    public final ImageUrlParser LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public ECImageXTmplParamsEditor LJI;

    @Override // X.InterfaceC1886480z59
    public final InterfaceC1884740z2L LIZ() {
        return this.LJI.LIZIZ;
    }

    @Override // X.InterfaceC1886480z59
    public final Integer LIZLLL() {
        return this.LJI.LIZLLL();
    }

    @Override // X.InterfaceC1886480z59
    public final String LJFF() {
        return this.LJI.LJFF();
    }

    @Override // X.InterfaceC1886480z59
    public final InterfaceC1884740z2L LJI() {
        return this.LJI.LIZ;
    }

    @Override // X.InterfaceC1886480z59
    public final boolean LJIIJ() {
        return this.LJI.LJIIJ();
    }

    @Override // X.AbstractC1886410z52
    public final InterfaceC974100bLZ LJIIL() {
        return this.LJI.LJI;
    }

    @Override // X.AbstractC1886410z52
    public final InterfaceC974100bLZ LJIILIIL() {
        return this.LJI.LIZIZ;
    }

    @Override // X.AbstractC1886410z52
    public final InterfaceC974100bLZ LJIILJJIL() {
        return this.LJI.LIZ;
    }

    @Override // X.InterfaceC1886480z59
    public final InterfaceC1884740z2L getQuality() {
        return this.LJI.LJI;
    }

    public final class ECImageXTmplParamsEditor implements InterfaceC1886480z59 {
        public final C1886530z5E LIZ;
        public final C1886530z5E LIZIZ;
        public final C1886530z5E LIZJ;
        public final C1886530z5E LIZLLL;
        public final C1886530z5E LJ;
        public final C1886530z5E LJFF;
        public final C1886530z5E LJI;
        public final InterfaceC404300FmT LJII;
        public final Lazy LJIIIIZZ;
        public final Lazy LJIIIZ;

        @Override // X.InterfaceC1886480z59
        public final String LJFF() {
            return (String) this.LJIIIIZZ.getValue();
        }

        @Override // X.InterfaceC1886480z59
        public final boolean LJIIJ() {
            return ((Boolean) this.LJIIIZ.getValue()).booleanValue();
        }

        @Override // X.InterfaceC1886480z59
        public final Integer LIZLLL() {
            int iIntValue;
            if (ECImageXUrlEditorImpl.this.LIZIZ() > 0 && ECImageXUrlEditorImpl.this.LIZJ() > 0) {
                if (LJIIJ()) {
                    return Integer.valueOf(ECImageXUrlEditorImpl.this.LIZIZ() * ECImageXUrlEditorImpl.this.LIZJ());
                }
                C1886530z5E c1886530z5E = this.LIZ;
                if (c1886530z5E.LIZLLL && this.LIZIZ.LIZLLL) {
                    Integer value = c1886530z5E.getValue();
                    int iIntValue2 = 0;
                    if (value != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer value2 = this.LIZIZ.getValue();
                    if (value2 != null) {
                        iIntValue2 = value2.intValue();
                    }
                    if (iIntValue == 0) {
                        if (iIntValue2 == 0) {
                            return Integer.valueOf(ECImageXUrlEditorImpl.this.LIZIZ() * ECImageXUrlEditorImpl.this.LIZJ());
                        }
                        return Integer.valueOf(((ECImageXUrlEditorImpl.this.LIZIZ() * iIntValue2) / ECImageXUrlEditorImpl.this.LIZJ()) * iIntValue2);
                    }
                    return Integer.valueOf(((ECImageXUrlEditorImpl.this.LIZJ() * iIntValue) / ECImageXUrlEditorImpl.this.LIZIZ()) * iIntValue);
                }
                return null;
            }
            return null;
        }

        public final InterfaceC974100bLZ LIZIZ(String str) {
            if (str == null) {
                return null;
            }
            switch (str.hashCode()) {
                case -1050356101:
                    if (!str.equals("resize_width")) {
                        return null;
                    }
                    return this.LIZ;
                case 651215103:
                    if (!str.equals("quality")) {
                        return null;
                    }
                    return this.LJI;
                case 1038216603:
                    if (!str.equals("crop_lx")) {
                        return null;
                    }
                    return this.LIZJ;
                case 1038216604:
                    if (!str.equals("crop_ly")) {
                        return null;
                    }
                    return this.LJ;
                case 1038216789:
                    if (!str.equals("crop_rx")) {
                        return null;
                    }
                    return this.LIZLLL;
                case 1038216790:
                    if (!str.equals("crop_ry")) {
                        return null;
                    }
                    return this.LJFF;
                case 1365704466:
                    if (!str.equals("resize_height")) {
                        return null;
                    }
                    return this.LIZIZ;
                default:
                    return null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:118:0x022b  */
        /* JADX WARN: Removed duplicated region for block: B:121:0x0232  */
        /* JADX WARN: Removed duplicated region for block: B:125:0x0241  */
        /* JADX WARN: Removed duplicated region for block: B:132:0x025b  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0131  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0147  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x017b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public ECImageXTmplParamsEditor(X.C1886570z5I r10) {
            /*
                Method dump skipped, instructions count: 608
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.tmplConv.ECImageXUrlEditorImpl.ECImageXTmplParamsEditor.<init>(com.bytedance.android.ec.core.imagex.tmplConv.ECImageXUrlEditorImpl, X.0z5I):void");
        }

        public final boolean LIZJ(Boolean bool, Object obj, String str) {
            Integer numValueOf;
            InterfaceC974100bLZ interfaceC974100bLZLIZIZ = LIZIZ(str);
            if (interfaceC974100bLZLIZIZ == null) {
                return false;
            }
            if (obj instanceof String) {
                String str2 = (String) obj;
                numValueOf = interfaceC974100bLZLIZIZ.LIZ(str2);
                if (numValueOf == null) {
                    numValueOf = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
                }
            } else if (obj instanceof Number) {
                numValueOf = Integer.valueOf(((Number) obj).intValue());
            } else {
                numValueOf = null;
            }
            if (bool != null && (interfaceC974100bLZLIZIZ instanceof C1886530z5E)) {
                C1886530z5E c1886530z5E = (C1886530z5E) interfaceC974100bLZLIZIZ;
                boolean zBooleanValue = bool.booleanValue();
                if (c1886530z5E.LJFF.LJFF) {
                    c1886530z5E.LJ = zBooleanValue;
                }
            }
            if (!interfaceC974100bLZLIZIZ.LIZJ(numValueOf)) {
                return false;
            }
            return true;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TmplParamType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TmplParamType[] $VALUES;
        public static final TmplParamType NUMBER;
        public static final TmplParamType QUALITY;

        public static EnumEntries<TmplParamType> getEntries() {
            return $ENTRIES;
        }

        public static TmplParamType[] values() {
            return (TmplParamType[]) $VALUES.clone();
        }

        static {
            TmplParamType tmplParamType = new TmplParamType("NUMBER", 0);
            NUMBER = tmplParamType;
            TmplParamType tmplParamType2 = new TmplParamType("QUALITY", 1);
            QUALITY = tmplParamType2;
            TmplParamType[] tmplParamTypeArr = {tmplParamType, tmplParamType2};
            $VALUES = tmplParamTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tmplParamTypeArr);
        }

        public static TmplParamType valueOf(String str) {
            return (TmplParamType) Enum.valueOf(TmplParamType.class, str);
        }

        public TmplParamType(String str, int i) {
        }
    }

    @Override // X.InterfaceC1886640z5P
    public final String LJIIIIZZ() {
        LJIIZILJ();
        return this.LIZJ.LIZLLL();
    }

    @Override // X.InterfaceC1886400z51
    public final String getFormat() {
        String str = this.LIZJ.LJIILL;
        if (str == null) {
            return "image";
        }
        return str;
    }

    public final void LJIIZILJ() {
        if (!this.LJ) {
            return;
        }
        boolean z = false;
        this.LJ = false;
        InterfaceC404300FmT interfaceC404300FmT = this.LJI.LJII;
        if (interfaceC404300FmT != null) {
            ArrayList arrayList = new ArrayList();
            List<String> customParams = interfaceC404300FmT.getCustomParams();
            if (customParams != null) {
                Iterator<T> it = customParams.iterator();
                while (it.hasNext()) {
                    InterfaceC974100bLZ interfaceC974100bLZLIZIZ = this.LJI.LIZIZ((String) it.next());
                    if (interfaceC974100bLZLIZIZ != null) {
                        arrayList.add(((C1886530z5E) interfaceC974100bLZLIZIZ).LIZLLL());
                    } else {
                        z = true;
                    }
                }
                if (z) {
                    ImageUrlParser imageUrlParser = this.LIZJ;
                    if (imageUrlParser.LIZ(null, imageUrlParser.LJIILJJIL)) {
                        imageUrlParser.LJIILJJIL = null;
                        return;
                    }
                    return;
                }
            }
            ImageUrlParser imageUrlParser2 = this.LIZJ;
            if (!imageUrlParser2.LIZ(arrayList, imageUrlParser2.LJIILJJIL)) {
                return;
            }
            imageUrlParser2.LJIILJJIL = arrayList;
        }
    }

    @Override // X.AbstractC1886410z52
    public final void LJIILL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ImageUrlParser imageUrlParser = this.LIZJ;
        if (imageUrlParser.LJ && imageUrlParser.LIZ(value, imageUrlParser.LJIILL)) {
            imageUrlParser.LJIILL = value;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECImageXUrlEditorImpl(C1886380z4z c1886380z4z, ImageUrlParser imageUrlParser, String originUrl) {
        super(imageUrlParser);
        Intrinsics.checkNotNullParameter(imageUrlParser, "imageUrlParser");
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        this.LIZIZ = c1886380z4z;
        this.LIZJ = imageUrlParser;
        this.LJI = new ECImageXTmplParamsEditor(this, null);
    }

    public final void LJIILLIIL(String str, String tmplName, C404190FmI targetTmplModel) {
        Intrinsics.checkNotNullParameter(tmplName, "tmplName");
        Intrinsics.checkNotNullParameter(targetTmplModel, "targetTmplModel");
        if (str != null) {
            ImageUrlParser imageUrlParser = this.LIZJ;
            if (imageUrlParser.LIZ(str, imageUrlParser.LJIIL)) {
                imageUrlParser.LJIIL = str;
            }
        }
        ImageUrlParser imageUrlParser2 = this.LIZJ;
        if (imageUrlParser2.LIZ(tmplName, imageUrlParser2.LJIILIIL)) {
            imageUrlParser2.LJIILIIL = tmplName;
        }
        ImageUrlParser imageUrlParser3 = this.LIZJ;
        if (imageUrlParser3.LIZ(Boolean.TRUE, Boolean.valueOf(imageUrlParser3.LJ))) {
            imageUrlParser3.LJ = true;
            imageUrlParser3.LJII = "/img/";
        }
        this.LJI = new ECImageXTmplParamsEditor(this, new C1886570z5I(this.LJI, targetTmplModel));
    }
}
