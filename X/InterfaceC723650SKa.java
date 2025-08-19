package X;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.api.params.EditMedia;
import java.util.List;

/* renamed from: X.0SKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC723650SKa {
    boolean LIZJ(CommitLevel commitLevel);

    void LJ(float f, CommitLevel commitLevel);

    boolean LJII(CommitLevel commitLevel);

    void LJIIIZ(NLETrackSlot nLETrackSlot, int i, int i2, CommitLevel commitLevel);

    void LJIILIIL(float f, List<? extends NLEResType> list, CommitLevel commitLevel);

    void LJIILLIIL(List<EditMedia> list, C0SHP c0shp, CommitLevel commitLevel);

    void LJIIZILJ(C0SHM c0shm, CommitLevel commitLevel);

    void LJIJ(NLETrackSlot nLETrackSlot, int i, int i2, int i3, CommitLevel commitLevel);

    void LJIJI(float f, CommitLevel commitLevel);

    boolean LJIJJ(CommitLevel commitLevel);

    void LJJI();

    boolean LJJIFFI(List<EditMedia> list);

    void LJJII(int i, int i2, NLETrackSlot nLETrackSlot, long j, long j2, long j3, boolean z, CommitLevel commitLevel);

    void LJJIII(boolean z, CommitLevel commitLevel);

    void LJJIIJ(NLETrackSlot nLETrackSlot, long j, long j2, CommitLevel commitLevel);

    void LJJIJ(C0SHM c0shm, CommitLevel commitLevel);

    NLETrackSlot LJJIL(List<EditMedia> list, C0SHP c0shp);

    void LJJJJZ(C0SHR c0shr);

    float LJJJZ();
}
