package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.livesdk.livecommerce.skin.ECLiveSkinUtil;
import com.bytedance.android.livesdk.livecommerce.skin.model.AbsECLiveSkinBaseUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBackgroundElement;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBaseViewUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBorderElement;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBtnUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinImageElement;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinPriceUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinTextElement;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OPA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OPA implements C0OIJ {
    public List<String> LIZ;
    public Map<String, ? extends AbsECLiveSkinBaseUIConfig> LIZIZ;

    @Override // X.C0OIJ
    public final Boolean LJIIJJI() {
        return Boolean.valueOf(this.LIZ.contains("instant_add_cart_large_size"));
    }

    @Override // X.C0OIJ
    public final Integer LIZIZ() {
        ECLiveSkinTextElement text;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJIIJI = LJJIJIIJI();
        if (eCLiveSkinBaseViewUIConfigLJJIJIIJI != null && (text = eCLiveSkinBaseViewUIConfigLJJIJIIJI.getText()) != null) {
            return Integer.valueOf(text.getFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final String LJ() {
        List<String> color;
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIL = LJJIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIL != null && (color = eCLiveSkinPriceUIConfigLJJIJIL.getColor()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) color);
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Integer LJFF() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIL = LJJIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIL.getSuffixFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final String LJI() {
        ECLiveSkinBackgroundElement background;
        List<String> color;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJIIJI = LJJIJIIJI();
        if (eCLiveSkinBaseViewUIConfigLJJIJIIJI != null && (background = eCLiveSkinBaseViewUIConfigLJJIJIIJI.getBackground()) != null && (color = background.getColor()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) color);
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Drawable LJII() {
        ECLiveSkinBackgroundElement background;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJ = LJJIJ("find_similar_btn", true);
        if (eCLiveSkinBaseViewUIConfigLJJIJ == null || (background = eCLiveSkinBaseViewUIConfigLJJIJ.getBackground()) == null) {
            return null;
        }
        ECLiveSkinBackgroundElement.Companion.getClass();
        return C0OPB.LIZ(background, null, null, null);
    }

    @Override // X.C0OIJ
    public final Integer LJIIIZ() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIL = LJJIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIL.getIntegerFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Integer LJIIL() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIIJIL = LJJIJIIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIIJIL.getDecimalFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Integer LJIILLIIL() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIIJIL = LJJIJIIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIIJIL.getSuffixFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final String LJIIZILJ() {
        List<String> color;
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIIJIL = LJJIJIIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIIJIL != null && (color = eCLiveSkinPriceUIConfigLJJIJIIJIL.getColor()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) color);
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Integer LJIJI() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIIJIL = LJJIJIIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIIJIL.getYuanTagFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final String LJIJJ() {
        ECLiveSkinTextElement text;
        List<String> color;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJIIJI = LJJIJIIJI();
        if (eCLiveSkinBaseViewUIConfigLJJIJIIJI != null && (text = eCLiveSkinBaseViewUIConfigLJJIJIIJI.getText()) != null && (color = text.getColor()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) color);
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Integer LJIL() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIL = LJJIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIL.getPrefixFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Integer LJJ() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIL = LJJIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIL.getYuanTagFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Integer LJJI() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIIJIL = LJJIJIIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIIJIL.getPrefixFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final String LJJII() {
        ECLiveSkinImageElement image;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJ = LJJIJ("stepper_sub", true);
        if (eCLiveSkinBaseViewUIConfigLJJIJ != null && (image = eCLiveSkinBaseViewUIConfigLJJIJ.getImage()) != null) {
            return image.getUrl();
        }
        return null;
    }

    @Override // X.C0OIJ
    public final List<Integer> LJJIII() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("buy_btn");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinBtnUIConfig) || absECLiveSkinBaseUIConfig == null) {
            return null;
        }
        return absECLiveSkinBaseUIConfig.getRadius();
    }

    @Override // X.C0OIJ
    public final Integer LJJIIJ() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIL = LJJIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIL.getDecimalFontSize());
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Integer LJJIIJZLJL() {
        ECLiveSkinPriceUIConfig eCLiveSkinPriceUIConfigLJJIJIIJIL = LJJIJIIJIL();
        if (eCLiveSkinPriceUIConfigLJJIJIIJIL != null) {
            return Integer.valueOf(eCLiveSkinPriceUIConfigLJJIJIIJIL.getIntegerFontSize());
        }
        return null;
    }

    public final ECLiveSkinBaseViewUIConfig LJJIJIIJI() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("explain_banner");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinBaseViewUIConfig)) {
            return null;
        }
        return (ECLiveSkinBaseViewUIConfig) absECLiveSkinBaseUIConfig;
    }

    public final ECLiveSkinPriceUIConfig LJJIJIIJIL() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("origin_price");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinPriceUIConfig)) {
            return null;
        }
        return (ECLiveSkinPriceUIConfig) absECLiveSkinBaseUIConfig;
    }

    public final ECLiveSkinPriceUIConfig LJJIJIL() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("price");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinPriceUIConfig)) {
            return null;
        }
        return (ECLiveSkinPriceUIConfig) absECLiveSkinBaseUIConfig;
    }

    @Override // X.C0OIJ
    public final Integer LIZ() {
        String str;
        ECLiveSkinTextElement text;
        List<String> color;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJ = LJJIJ("find_similar_btn", true);
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        if (eCLiveSkinBaseViewUIConfigLJJIJ != null && (text = eCLiveSkinBaseViewUIConfigLJJIJ.getText()) != null && (color = text.getColor()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) color);
        } else {
            str = null;
        }
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(str);
        if (numLIZIZ == null) {
            return null;
        }
        return Integer.valueOf(numLIZIZ.intValue());
    }

    @Override // X.C0OIJ
    public final int LIZJ() {
        Object obj;
        ECLiveSkinBaseViewUIConfig enabled;
        ECLiveSkinTextElement text;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        ECLiveSkinBtnUIConfig eCLiveSkinBtnUIConfig = null;
        if (map != null) {
            obj = (AbsECLiveSkinBaseUIConfig) map.get("buy_btn");
        } else {
            obj = null;
        }
        if (obj instanceof ECLiveSkinBtnUIConfig) {
            eCLiveSkinBtnUIConfig = (ECLiveSkinBtnUIConfig) obj;
        }
        if (eCLiveSkinBtnUIConfig == null || (enabled = eCLiveSkinBtnUIConfig.getEnabled()) == null || (text = enabled.getText()) == null) {
            return 0;
        }
        return text.getFontSize();
    }

    @Override // X.C0OIJ
    public final Integer LIZLLL() {
        String str;
        ECLiveSkinTextElement text;
        List<String> color;
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJ = LJJIJ("buy_btn", true);
        if (eCLiveSkinBaseViewUIConfigLJJIJ != null && (text = eCLiveSkinBaseViewUIConfigLJJIJ.getText()) != null && (color = text.getColor()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) color);
        } else {
            str = null;
        }
        eCColorUtils.getClass();
        return ECColorUtils.LIZIZ(str);
    }

    @Override // X.C0OIJ
    public final Integer LJIILIIL() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig;
        ECLiveSkinTextElement text;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("stepper_count");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinBaseViewUIConfig) || (eCLiveSkinBaseViewUIConfig = (ECLiveSkinBaseViewUIConfig) absECLiveSkinBaseUIConfig) == null || (text = eCLiveSkinBaseViewUIConfig.getText()) == null) {
            return null;
        }
        return Integer.valueOf(text.getFontSize());
    }

    @Override // X.C0OIJ
    public final String LJIILJJIL() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig;
        ECLiveSkinTextElement text;
        List<String> color;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("price_desc");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinBaseViewUIConfig) || (eCLiveSkinBaseViewUIConfig = (ECLiveSkinBaseViewUIConfig) absECLiveSkinBaseUIConfig) == null || (text = eCLiveSkinBaseViewUIConfig.getText()) == null || (color = text.getColor()) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) color);
    }

    @Override // X.C0OIJ
    public final Integer LJIJ() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig;
        ECLiveSkinTextElement text;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("price_desc");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinBaseViewUIConfig) || (eCLiveSkinBaseViewUIConfig = (ECLiveSkinBaseViewUIConfig) absECLiveSkinBaseUIConfig) == null || (text = eCLiveSkinBaseViewUIConfig.getText()) == null) {
            return null;
        }
        return Integer.valueOf(text.getFontSize());
    }

    @Override // X.C0OIJ
    public final String LJJIFFI() {
        ECLiveSkinImageElement image;
        String resourceName;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJIIJI = LJJIJIIJI();
        if (eCLiveSkinBaseViewUIConfigLJJIJIIJI != null && (image = eCLiveSkinBaseViewUIConfigLJJIJIIJI.getImage()) != null && (resourceName = image.getResourceName()) != null) {
            ECLiveSkinUtil.LIZ.getClass();
            String str = ECLiveSkinUtil.LIZJ.get(resourceName);
            if (str != null) {
                return str;
            }
            return resourceName;
        }
        return null;
    }

    @Override // X.C0OIJ
    public final Integer LJIILL() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig;
        String str;
        List<String> color;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("stepper_count");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinBaseViewUIConfig) || (eCLiveSkinBaseViewUIConfig = (ECLiveSkinBaseViewUIConfig) absECLiveSkinBaseUIConfig) == null) {
            return null;
        }
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        ECLiveSkinTextElement text = eCLiveSkinBaseViewUIConfig.getText();
        if (text != null && (color = text.getColor()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) color);
        } else {
            str = null;
        }
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(str);
        if (numLIZIZ == null) {
            return null;
        }
        return Integer.valueOf(numLIZIZ.intValue());
    }

    @Override // X.C0OIJ
    public final Drawable LJIIIIZZ() {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfig;
        List<String> color;
        String str;
        List<String> color2;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        GradientDrawable gradientDrawable = null;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get("explain_bg");
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if ((absECLiveSkinBaseUIConfig instanceof ECLiveSkinBaseViewUIConfig) && (eCLiveSkinBaseViewUIConfig = (ECLiveSkinBaseViewUIConfig) absECLiveSkinBaseUIConfig) != null) {
            ECLiveSkinBackgroundElement background = eCLiveSkinBaseViewUIConfig.getBackground();
            ECLiveSkinBorderElement border = eCLiveSkinBaseViewUIConfig.getBorder();
            List<Integer> radius = eCLiveSkinBaseViewUIConfig.getRadius();
            if (background != null || border != null) {
                gradientDrawable = new GradientDrawable();
                if (radius != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(radius, 10));
                    Iterator<T> it = radius.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Float.valueOf(UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(((Number) it.next()).intValue()))));
                    }
                    if (arrayList.size() == 4) {
                        gradientDrawable.setCornerRadii(CollectionsKt___CollectionsKt.toFloatArray(arrayList));
                    } else {
                        Float f = (Float) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                        if (f != null) {
                            gradientDrawable.setCornerRadius(f.floatValue());
                        }
                    }
                }
                if (background != null && (color2 = background.getColor()) != null && (!color2.isEmpty())) {
                    ArrayList arrayList2 = new ArrayList();
                    for (String str2 : color2) {
                        ECColorUtils.INSTANCE.getClass();
                        Integer numLIZIZ = ECColorUtils.LIZIZ(str2);
                        if (numLIZIZ != null) {
                            arrayList2.add(Integer.valueOf(numLIZIZ.intValue()));
                        }
                    }
                    if (arrayList2.size() == 1) {
                        Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
                        if (num != null) {
                            gradientDrawable.setColor(num.intValue());
                        }
                    } else if (arrayList2.size() > 1) {
                        gradientDrawable.setColors(CollectionsKt___CollectionsKt.toIntArray(arrayList2));
                        gradientDrawable.setGradientType(0);
                        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                    }
                }
                if (border != null && (color = border.getColor()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) color)) != null) {
                    ECColorUtils.INSTANCE.getClass();
                    Integer numLIZIZ2 = ECColorUtils.LIZIZ(str);
                    if (numLIZIZ2 != null) {
                        gradientDrawable.setStroke((int) UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(border.getBorderWidth())), numLIZIZ2.intValue());
                        return gradientDrawable;
                    }
                }
            }
        }
        return gradientDrawable;
    }

    public C0OPA(List<String> themes) {
        Intrinsics.checkNotNullParameter(themes, "themes");
        this.LIZ = themes;
        ECLiveSkinUtil.LIZ.getClass();
        this.LIZIZ = ECLiveSkinUtil.LJFF("promotion_card", themes);
    }

    @Override // X.C0OIJ
    public final Drawable LJIIJ(boolean z) {
        ECLiveSkinBackgroundElement background;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJ = LJJIJ("buy_btn", z);
        if (eCLiveSkinBaseViewUIConfigLJJIJ == null || (background = eCLiveSkinBaseViewUIConfigLJJIJ.getBackground()) == null) {
            return null;
        }
        ECLiveSkinBackgroundElement.Companion.getClass();
        return C0OPB.LIZ(background, null, null, null);
    }

    @Override // X.C0OIJ
    public final String LJIJJLI(boolean z) {
        ECLiveSkinImageElement image;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJ = LJJIJ("stepper_add", z);
        if (eCLiveSkinBaseViewUIConfigLJJIJ != null && (image = eCLiveSkinBaseViewUIConfigLJJIJ.getImage()) != null) {
            return image.getUrl();
        }
        return null;
    }

    public final Drawable LJJIIZI(boolean z) {
        ECLiveSkinBackgroundElement background;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJ = LJJIJ("add_cart_btn", z);
        if (eCLiveSkinBaseViewUIConfigLJJIJ == null || (background = eCLiveSkinBaseViewUIConfigLJJIJ.getBackground()) == null) {
            return null;
        }
        ECLiveSkinBackgroundElement.Companion.getClass();
        return C0OPB.LIZ(background, null, null, null);
    }

    @Override // X.C0OIJ
    public final Integer LJJIIZ(boolean z) {
        String resourceName;
        ECLiveSkinImageElement image;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLJJIJ = LJJIJ("add_cart_btn", z);
        if (eCLiveSkinBaseViewUIConfigLJJIJ != null && (image = eCLiveSkinBaseViewUIConfigLJJIJ.getImage()) != null) {
            resourceName = image.getResourceName();
        } else {
            resourceName = null;
        }
        if (resourceName == null) {
            return null;
        }
        try {
            ECLiveSkinUtil.LIZ.getClass();
            return ECLiveSkinUtil.LIZIZ(resourceName);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ski.ecl35", "gacar1icres4id", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    public final ECLiveSkinBaseViewUIConfig LJJIJ(String str, boolean z) {
        AbsECLiveSkinBaseUIConfig absECLiveSkinBaseUIConfig;
        ECLiveSkinBtnUIConfig eCLiveSkinBtnUIConfig;
        Map<String, ? extends AbsECLiveSkinBaseUIConfig> map = this.LIZIZ;
        if (map != null) {
            absECLiveSkinBaseUIConfig = map.get(str);
        } else {
            absECLiveSkinBaseUIConfig = null;
        }
        if (!(absECLiveSkinBaseUIConfig instanceof ECLiveSkinBtnUIConfig) || (eCLiveSkinBtnUIConfig = (ECLiveSkinBtnUIConfig) absECLiveSkinBaseUIConfig) == null) {
            return null;
        }
        if (z) {
            return eCLiveSkinBtnUIConfig.getEnabled();
        }
        return eCLiveSkinBtnUIConfig.getDisabled();
    }
}
