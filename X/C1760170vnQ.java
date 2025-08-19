package X;

import com.im.platform.aweme.moment.wrapper.NotesInfoStub;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760170vnQ {
    public static final NotesInfo LIZ(NotesInfoStub notesInfoStub) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(notesInfoStub, "<this>");
        String itemId = notesInfoStub.getItemId();
        String text = notesInfoStub.getText();
        boolean hasDigg = notesInfoStub.getHasDigg();
        Long createTime = notesInfoStub.getCreateTime();
        Long textTtl = notesInfoStub.getTextTtl();
        String fakeId = notesInfoStub.getFakeId();
        Integer scope = notesInfoStub.getScope();
        if (scope != null) {
            iIntValue = scope.intValue();
        } else {
            iIntValue = 1;
        }
        String publishId = notesInfoStub.getPublishId();
        return new NotesInfo(itemId, text, hasDigg, createTime, textTtl, notesInfoStub.getNotesType(), notesInfoStub.getDuration(), notesInfoStub.getTexts(), fakeId, iIntValue, publishId, null);
    }
}
