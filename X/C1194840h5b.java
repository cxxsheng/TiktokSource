package X;

import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0h5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194840h5b extends C1183850gns<C1194880h5f> {
    public static final /* synthetic */ KProperty<Object>[] LJJIZ;
    public final C1183910gny LIZLLL;
    public final C1183910gny LJ;
    public final C1183910gny LJFF;
    public final C1183910gny LJI;
    public final C1183910gny LJII;
    public final C1183900gnx LJIIIIZZ;
    public final C1183910gny LJIIIZ;
    public final C1183910gny LJIIJ;
    public final C1183910gny LJIIJJI;
    public final C1183910gny LJIIL;
    public final C1183910gny LJIILIIL;
    public final C1183910gny LJIILJJIL;
    public final C1183910gny LJIILL;
    public final C1183910gny LJIILLIIL;
    public final C1183910gny LJIIZILJ;
    public final C1183910gny LJIJ;
    public final C1183910gny LJIJI;
    public final C1183910gny LJIJJ;
    public final C1183910gny LJIJJLI;
    public final C1183910gny LJIL;
    public final C1183910gny LJJ;
    public final C1183910gny LJJI;
    public final C1183910gny LJJIFFI;
    public final C1183910gny LJJII;
    public final C1183910gny LJJIII;
    public final C1183910gny LJJIIJ;
    public final C1183910gny LJJIIJZLJL;
    public final C1183910gny LJJIIZ;
    public final C1183910gny LJJIIZI;
    public final C1183910gny LJJIJ;
    public final C1183910gny LJJIJIIJI;
    public final C1183910gny LJJIJIIJIL;
    public final C1183910gny LJJIJIL;
    public final C1183910gny LJJIJL;
    public final C1183910gny LJJIJLIJ;
    public final C1183910gny LJJIL;

    public final String LJJJ() {
        return (String) this.LJIIJJI.getValue(this, LJJIZ[8]);
    }

    public final String LJJJI() {
        return (String) this.LJFF.getValue(this, LJJIZ[2]);
    }

    public final Integer LJJJIL() {
        return (Integer) this.LJI.getValue(this, LJJIZ[3]);
    }

    public final String LJJJJ() {
        return (String) this.LJIILIIL.getValue(this, LJJIZ[10]);
    }

    public final TypedOutput LJJJJI() {
        return (TypedOutput) this.LIZLLL.getValue(this, LJJIZ[0]);
    }

    public final String LJJJJIZL() {
        return (String) this.LJIIJ.getValue(this, LJJIZ[7]);
    }

    public C1194840h5b() {
        super(null);
        this.LIZLLL = LIZLLL(null, "image");
        this.LJ = LIZLLL(null, "image_uri");
        this.LJFF = LIZLLL(null, "detection");
        this.LJI = LIZLLL(null, "detection_index");
        this.LJII = LIZLLL(null, "level");
        this.LJIIIIZZ = LIZJ(0, "need_chunk");
        this.LJIIIZ = LIZLLL(null, "pre_general_query");
        this.LJIIJ = LIZLLL(null, "mmobject_tag");
        this.LJIIJJI = LIZLLL(null, "aweme_id");
        this.LJIIL = LIZLLL(null, "item_play_time");
        this.LJIILIIL = LIZLLL(null, "enter_from_second");
        this.LJIILJJIL = LIZLLL(null, "enter_from_third");
        this.LJIILL = LIZLLL(null, MiPushMessage.KEY_EXTRA);
        this.LJIILLIIL = LIZLLL("", "user_avatar_shrink");
        this.LJIIZILJ = LIZLLL("", "video_cover_shrink");
        this.LJIJ = LIZLLL("", "mmobject_source");
        this.LJIJI = LIZLLL(null, "bcm_chain");
        this.LJIJJ = LIZLLL(null, "image_url");
        this.LJIJJLI = LIZLLL("", "vision_extra");
        this.LJIL = LIZLLL(null, "user_query");
        this.LJJ = LIZLLL(null, "hidden_tab");
        this.LJJI = LIZLLL(null, "is_pic_inflow");
        this.LJJIFFI = LIZLLL(null, "search_id_for_sync");
        this.LJJII = LIZLLL(null, "vision_suggest_words_extra");
        this.LJJIII = LIZLLL(null, "is_vision_suggest_mode");
        this.LJJIIJ = LIZLLL(null, "circle_or_click_to_search");
        this.LJJIIJZLJL = LIZLLL(null, "is_load_more");
        this.LJJIIZ = LIZLLL(null, "is_draw_page");
        this.LJJIIZI = LIZLLL(null, "draw_page_enter_method");
        this.LJJIJ = LIZLLL(null, "require_full_box");
        this.LJJIJIIJI = LIZLLL(null, "need_ocr");
        this.LJJIJIIJIL = LIZLLL(null, "is_text_search");
        this.LJJIJIL = LIZLLL(null, "vision_ai_new_framework");
        this.LJJIJL = LIZLLL(null, "ai_need_double_column");
        this.LJJIJLIJ = LIZLLL(null, "first_search_need_ai_card");
        this.LJJIL = LIZLLL(null, "ai_search_conversation_id");
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1194840h5b.class, "image", "getImage()Lcom/bytedance/retrofit2/mime/TypedOutput;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1194840h5b.class, "imageTosUri", "getImageTosUri()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1194840h5b.class, "detection", "getDetection()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1194840h5b.class, "detectionIdx", "getDetectionIdx()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1194840h5b.class, "level", "getLevel()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1194840h5b.class, "needChunk", "getNeedChunk()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1194840h5b.class, "preGeneralQuery", "getPreGeneralQuery()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1194840h5b.class, "mmobjectTag", "getMmobjectTag()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(C1194840h5b.class, "awemeId", "getAwemeId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(C1194840h5b.class, "itemPlayTime", "getItemPlayTime()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(C1194840h5b.class, "enterFromSecond", "getEnterFromSecond()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(C1194840h5b.class, "enterFromThird", "getEnterFromThird()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(C1194840h5b.class, MiPushMessage.KEY_EXTRA, "getExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(C1194840h5b.class, "userAvatarShrink", "getUserAvatarShrink()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(C1194840h5b.class, "videoCoverShrink", "getVideoCoverShrink()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(C1194840h5b.class, "mmobjectSource", "getMmobjectSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(C1194840h5b.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(C1194840h5b.class, "imageUrl", "getImageUrl()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(C1194840h5b.class, "visionExtra", "getVisionExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(C1194840h5b.class, "query", "getQuery()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(C1194840h5b.class, "hiddenTab", "getHiddenTab()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(C1194840h5b.class, "isPicInflow", "isPicInflow()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        MutablePropertyReference1Impl mutablePropertyReference1Impl23 = new MutablePropertyReference1Impl(C1194840h5b.class, "searchIdForSync", "getSearchIdForSync()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl23);
        MutablePropertyReference1Impl mutablePropertyReference1Impl24 = new MutablePropertyReference1Impl(C1194840h5b.class, "visionSuggestWordsExtra", "getVisionSuggestWordsExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl24);
        MutablePropertyReference1Impl mutablePropertyReference1Impl25 = new MutablePropertyReference1Impl(C1194840h5b.class, "isVisionSuggestMode", "isVisionSuggestMode()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl25);
        MutablePropertyReference1Impl mutablePropertyReference1Impl26 = new MutablePropertyReference1Impl(C1194840h5b.class, "isCircleOrClick", "isCircleOrClick()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl26);
        MutablePropertyReference1Impl mutablePropertyReference1Impl27 = new MutablePropertyReference1Impl(C1194840h5b.class, "isLoadMore", "isLoadMore()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl27);
        MutablePropertyReference1Impl mutablePropertyReference1Impl28 = new MutablePropertyReference1Impl(C1194840h5b.class, "isDrawPage", "isDrawPage()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl28);
        MutablePropertyReference1Impl mutablePropertyReference1Impl29 = new MutablePropertyReference1Impl(C1194840h5b.class, "drawPageEnterMethod", "getDrawPageEnterMethod()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl29);
        MutablePropertyReference1Impl mutablePropertyReference1Impl30 = new MutablePropertyReference1Impl(C1194840h5b.class, "requireFullBox", "getRequireFullBox()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl30);
        MutablePropertyReference1Impl mutablePropertyReference1Impl31 = new MutablePropertyReference1Impl(C1194840h5b.class, "needOcr", "getNeedOcr()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl31);
        MutablePropertyReference1Impl mutablePropertyReference1Impl32 = new MutablePropertyReference1Impl(C1194840h5b.class, "isTextSearch", "isTextSearch()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl32);
        MutablePropertyReference1Impl mutablePropertyReference1Impl33 = new MutablePropertyReference1Impl(C1194840h5b.class, "visionAiNewFramework", "getVisionAiNewFramework()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl33);
        MutablePropertyReference1Impl mutablePropertyReference1Impl34 = new MutablePropertyReference1Impl(C1194840h5b.class, "aiNeedDoubleColumn", "getAiNeedDoubleColumn()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl34);
        MutablePropertyReference1Impl mutablePropertyReference1Impl35 = new MutablePropertyReference1Impl(C1194840h5b.class, "firstSearchNeedAiCard", "getFirstSearchNeedAiCard()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl35);
        MutablePropertyReference1Impl mutablePropertyReference1Impl36 = new MutablePropertyReference1Impl(C1194840h5b.class, "aiSearchConversationId", "getAiSearchConversationId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl36);
        LJJIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22, mutablePropertyReference1Impl23, mutablePropertyReference1Impl24, mutablePropertyReference1Impl25, mutablePropertyReference1Impl26, mutablePropertyReference1Impl27, mutablePropertyReference1Impl28, mutablePropertyReference1Impl29, mutablePropertyReference1Impl30, mutablePropertyReference1Impl31, mutablePropertyReference1Impl32, mutablePropertyReference1Impl33, mutablePropertyReference1Impl34, mutablePropertyReference1Impl35, mutablePropertyReference1Impl36};
    }

    public final void LJJJJJ(String str) {
        this.LJIJI.setValue(this, LJJIZ[16], str);
    }

    public final void LJJJJJL(String str) {
        this.LJFF.setValue(this, LJJIZ[2], str);
    }

    public final void LJJJJL(Integer num) {
        this.LJI.setValue(this, LJJIZ[3], num);
    }

    public final void LJJJJLI(String str) {
        this.LJIILL.setValue(this, LJJIZ[12], str);
    }

    public final void LJJJJLL(TypedByteArray typedByteArray) {
        this.LIZLLL.setValue(this, LJJIZ[0], typedByteArray);
    }

    public final void LJJJJZ(String str) {
        this.LJ.setValue(this, LJJIZ[1], str);
    }

    public final void LJJJJZI(String str) {
        this.LJIIJ.setValue(this, LJJIZ[7], str);
    }

    public final void LJJJLIIL(int i) {
        this.LJIIIIZZ.setValue(this, LJJIZ[5], Integer.valueOf(i));
    }

    public final void LJJJLL(String str) {
        this.LJIL.setValue(this, LJJIZ[19], str);
    }

    public final void LJJJLZIJ(String str) {
        this.LJIJJLI.setValue(this, LJJIZ[18], str);
    }
}
