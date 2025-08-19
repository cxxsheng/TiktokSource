package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;

/* renamed from: X.0SHZ, reason: invalid class name */
/* loaded from: classes10.dex */
public interface C0SHZ {
    FragmentActivity getActivity();

    InterfaceC723080SHv getEditor();

    InterfaceC722930SHg getEnvVariables();

    boolean getHasInitialized();

    LifecycleOwner getLifecycleOwner();

    NLETrack getMainTrack();

    INLEMediaSession getNleSession();

    InterfaceC723030SHq getPlayer();

    void getSelectedSlotTimeRange(long[] jArr, Integer num);

    NLETrack getSelectedTrack();

    NLETrackSlot getSelectedTrackSlot();

    InterfaceC722940SHh getUndoRedoManager();
}
