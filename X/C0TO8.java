package X;

import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TO8, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TO8 {
    public static final DuetContext LIZ(EditDuetModel editDuetModel) {
        int iIntValue = 0;
        DuetContext duetContext = new DuetContext(0);
        if (editDuetModel != null) {
            duetContext.c = editDuetModel.getDuetVideoPath();
            duetContext.d = editDuetModel.getDuetAudioPath();
            duetContext.h = editDuetModel.getDuetVideoWidth();
            duetContext.i = editDuetModel.getDuetVideoHeight();
            duetContext.j = editDuetModel.getDuetLayout();
            String duetLayoutMode = editDuetModel.getDuetLayoutMode();
            if (duetLayoutMode == null) {
                duetLayoutMode = "";
            }
            duetContext.o = duetLayoutMode;
            Integer duetLayoutDirection = editDuetModel.getDuetLayoutDirection();
            if (duetLayoutDirection != null) {
                iIntValue = duetLayoutDirection.intValue();
            }
            duetContext.p = iIntValue;
            duetContext.b = editDuetModel.getDuetItemId();
            duetContext.r = editDuetModel.getDuetOrigin();
            duetContext.e = editDuetModel.getSuggestHumanVolume();
            duetContext.f = editDuetModel.getSuggestVideoVolume();
            duetContext.g = editDuetModel.getSuccessEnableAEC();
            duetContext.s = editDuetModel.isDuetSing();
            duetContext.f12349t = editDuetModel.isDuetUpload();
            duetContext.u = editDuetModel.getDuetUploadType();
            duetContext.v = editDuetModel.getChorusMethod();
            duetContext.w = editDuetModel.getDuetGroupDuration();
            duetContext.z = editDuetModel.getMaterialMediaType();
            duetContext.A = editDuetModel.getOriginDuetResourceUri();
            duetContext.B = editDuetModel.getDuetCreateMediaType();
            duetContext.C = editDuetModel.getDuetCreateDuration();
            duetContext.D = editDuetModel.getDuetDefaultProp();
        }
        return duetContext;
    }

    public static final EditDuetModel LIZIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        EditDuetModel editDuetModel = new EditDuetModel();
        DuetContext duetContext = shortVideoContext.b.s;
        editDuetModel.setDuetItemId(duetContext.b);
        editDuetModel.setDuetLayout(duetContext.j);
        editDuetModel.setDuetHashTag(duetContext.a);
        String str = duetContext.c;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        editDuetModel.setDuetVideoPath(str);
        String str3 = duetContext.d;
        if (str3 == null) {
            str3 = "";
        }
        editDuetModel.setDuetAudioPath(str3);
        editDuetModel.setDuetVideoWidth(duetContext.h);
        editDuetModel.setDuetVideoHeight(duetContext.i);
        editDuetModel.setDuetLayoutDirection(Integer.valueOf(duetContext.p));
        editDuetModel.setDuetLayoutMode(duetContext.o);
        String str4 = duetContext.r;
        if (str4 != null) {
            str2 = str4;
        }
        editDuetModel.setDuetOrigin(str2);
        editDuetModel.setSuggestHumanVolume(duetContext.e);
        editDuetModel.setSuggestVideoVolume(duetContext.f);
        editDuetModel.setSuccessEnableAEC(duetContext.g);
        editDuetModel.setDuetSing(duetContext.s);
        editDuetModel.setDuetUpload(duetContext.f12349t);
        editDuetModel.setDuetUploadType(duetContext.u);
        editDuetModel.setChorusMethod(duetContext.v);
        editDuetModel.setDuetGroupDuration(duetContext.w);
        editDuetModel.setDuetOriginalGroupId(duetContext.y);
        editDuetModel.setDuetGroupId(duetContext.x);
        editDuetModel.setMaterialMediaType(duetContext.z);
        editDuetModel.setOriginDuetResourceUri(duetContext.A);
        editDuetModel.setDuetCreateMediaType(duetContext.B);
        editDuetModel.setDuetCreateDuration(duetContext.C);
        editDuetModel.setDuetDefaultProp(duetContext.D);
        editDuetModel.setDuetAuthor(shortVideoContext.f5);
        editDuetModel.setReactionAuthor(shortVideoContext.h5);
        return editDuetModel;
    }
}
