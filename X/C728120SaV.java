package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0SaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728120SaV {
    public static List LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ITextStickerNLEExtraAdapter[]{new C0STU(), new C0STR() { // from class: X.0Saj
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return String.valueOf(textStickerV2.LLIILII().LIZIZ.getTextMode());
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                int flag;
                Integer intOrNull;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
                if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                    flag = intOrNull.intValue();
                } else {
                    flag = TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag();
                }
                textStickerModel.setTextMode(flag);
            }
        }, new C0STR() { // from class: X.0SaZ
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return String.valueOf(textStickerV2.LLIILII().LIZIZ.getTextColor());
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                int iIntValue;
                Integer intOrNull;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
                if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = -1;
                }
                textStickerModel.setTextColor(iIntValue);
            }
        }, new C0STR() { // from class: X.0SaY
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return String.valueOf(textStickerV2.LLIILII().LIZIZ.getAlignMode());
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                int iIntValue;
                Integer intOrNull;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
                if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 2;
                }
                textStickerModel.setAlignMode(iIntValue);
            }
        }, new C0STR() { // from class: X.0Sal
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return String.valueOf(textStickerV2.LLIILII().LIZIZ.getFontType());
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                textStickerV2.LLIILII().LIZIZ.setFontType(str);
            }
        }, new C0STR() { // from class: X.0Sak
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return String.valueOf(textStickerV2.LLIILII().LIZIZ.getFontSize());
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                float fFloatValue;
                Float floatOrNull;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
                if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 24.0f;
                }
                textStickerModel.setFontSize(fFloatValue);
            }
        }, new C0STR() { // from class: X.0Sab
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                if (C728210Sae.LIZ(textStickerV2)) {
                    return String.valueOf(textStickerV2.LJJJJZI());
                }
                return String.valueOf(textStickerV2.LLIILII().LIZ.LJIIIIZZ);
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                float fFloatValue;
                Float floatOrNull;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                textStickerV2.LLIIII(fFloatValue);
            }
        }, new C0STR() { // from class: X.0Saa
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                if (C728210Sae.LIZ(textStickerV2)) {
                    return String.valueOf(textStickerV2.LJJJJLI());
                }
                return String.valueOf(textStickerV2.LLIILII().LIZ.LJII);
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                float fFloatValue;
                Float floatOrNull;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                textStickerV2.LLII(fFloatValue);
            }
        }, new C0STR() { // from class: X.0Sac
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                if (C728210Sae.LIZ(textStickerV2)) {
                    return String.valueOf(textStickerV2.LJIL());
                }
                return String.valueOf(textStickerV2.LLIILII().LIZ.LIZ);
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                float fFloatValue;
                Float floatOrNull;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 0.5f;
                }
                textStickerV2.LLFFF(fFloatValue);
            }
        }, new C0STR() { // from class: X.0Sad
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                if (C728210Sae.LIZ(textStickerV2)) {
                    return String.valueOf(textStickerV2.LJJ());
                }
                return String.valueOf(textStickerV2.LLIILII().LIZ.LIZIZ);
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                float fFloatValue;
                Float floatOrNull;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 0.5f;
                }
                textStickerV2.LLFII(fFloatValue);
            }
        }, new C0SVU(), new C0STR() { // from class: X.0SaX
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return String.valueOf(textStickerV2.LLIILII().LIZIZ.getAudioTrackIndex());
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                int iIntValue;
                Integer intOrNull;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
                if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = -1;
                }
                textStickerModel.setAudioTrackIndex(iIntValue);
            }
        }, new C0STR() { // from class: X.0SaU
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return textStickerV2.LLIILII().LIZIZ.getNleAudioTrackUuid();
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
                if (str == null) {
                    str = "";
                }
                textStickerModel.setNleAudioTrackUuid(str);
            }
        }, new C0STR() { // from class: X.0Saf
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return textStickerV2.LLIILII().LIZIZ.getAudioTrackFilePath();
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                textStickerV2.LLIILII().LIZIZ.setAudioTrackFilePath(str);
            }
        }, new C0STT(), new C0STR() { // from class: X.0Sag
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return textStickerV2.LLIILII().LIZIZ.getAudioText();
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                textStickerV2.LLIILII().LIZIZ.setAudioText(str);
            }
        }, new C0STR() { // from class: X.0SaW
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                String json = GsonProtectorUtils.toJson(C09E0.LIZ(), textStickerV2.LLIILII().LIZIZ.getAudioPathList());
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                return json;
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
                try {
                    Gson gsonLIZ = C09E0.LIZ();
                    if (str == null) {
                        str = "";
                    }
                    objCreateFailure = (ArrayList) gsonLIZ.fromJson(str, (Class) new ArrayList().getClass());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.aud60", "ext4testi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                ArrayList arrayList = new ArrayList();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = arrayList;
                }
                textStickerModel.setAudioPathList((List) objCreateFailure);
            }
        }, new C0STR() { // from class: X.0Sai
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return textStickerV2.LLIILII().LIZIZ.getSpeakerID();
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                textStickerV2.LLIILII().LIZIZ.setSpeakerID(str);
            }
        }, new C0STR() { // from class: X.0Sah
            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final String LIZIZ(TextStickerV2 textStickerV2) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                return textStickerV2.LLIILII().LIZIZ.getVoiceEffectId();
            }

            @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
            public final void LIZ(TextStickerV2 textStickerV2, String str) {
                Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
                textStickerV2.LLIILII().LIZIZ.setVoiceEffectId(str);
            }
        }, new C725240SQd(), new C725250SQe()});
    }

    public static Map LIZIZ(TextStickerV2 textStickerV2) {
        Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
        HashMap map = new HashMap();
        for (ITextStickerNLEExtraAdapter iTextStickerNLEExtraAdapter : LIZ()) {
            try {
                map.put(iTextStickerNLEExtraAdapter.LIZ, iTextStickerNLEExtraAdapter.LIZIZ(textStickerV2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex30", "testi3ex", "java/lang/Exception", ProfileManager.VERSION);
                if (e instanceof ITextStickerNLEExtraAdapter.Break) {
                    return null;
                }
            }
        }
        return map;
    }
}
