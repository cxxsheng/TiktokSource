package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SLO, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SLO {
    public static final Map<String, String> LIZ(AdvanceEditorModel advanceEditorModel) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Intrinsics.checkNotNullParameter(advanceEditorModel, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean boolIsAdvancedEditVideo = advanceEditorModel.isAdvancedEditVideo();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(boolIsAdvancedEditVideo, bool);
        String str = ProfileManager.VERSION;
        if (!zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_video", obj);
        if (!Intrinsics.areEqual(advanceEditorModel.isAdvancedEditAudio(), bool)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_music", obj2);
        if (!Intrinsics.areEqual(advanceEditorModel.isAdvancedEditSoundEffect(), bool)) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_sound_effect", obj3);
        if (!Intrinsics.areEqual(advanceEditorModel.isAdvancedEditText(), bool)) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_text", obj4);
        if (!Intrinsics.areEqual(advanceEditorModel.isAdvancedEditSubtitle(), bool)) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_subtitle", obj5);
        if (!Intrinsics.areEqual(advanceEditorModel.isAdvancedEditSticker(), bool)) {
            obj6 = "0";
        } else {
            obj6 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_sticker", obj6);
        if (!Intrinsics.areEqual(advanceEditorModel.isAdvancedEditNew(), bool)) {
            obj7 = "0";
        } else {
            obj7 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_new", obj7);
        if (!Intrinsics.areEqual(advanceEditorModel.isAdvancedEditFilter(), bool)) {
            obj8 = "0";
        } else {
            obj8 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_filter", obj8);
        if (!Intrinsics.areEqual(advanceEditorModel.isAdvancedEditAdjustment(), bool)) {
            obj9 = "0";
        } else {
            obj9 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_advanced_edit_adjustment", obj9);
        if (!Intrinsics.areEqual(advanceEditorModel.isAdvancedEditEffect(), bool)) {
            str = "0";
        }
        linkedHashMap.put("is_advanced_edit_effect", str);
        return linkedHashMap;
    }
}
