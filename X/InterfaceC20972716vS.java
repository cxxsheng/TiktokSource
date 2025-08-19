package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.16vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20972716vS extends InterfaceC21248317yo<InterfaceC20972716vS> {
    public static final C17UO LLIIZ = C17UO.LIZ;

    int getAbnormalAudioReviewCheckWindow();

    int getAbnormalAudioReviewThreshold();

    boolean getActiveDetectAbnormalReasonEnable();

    int getDiagnosisDuration();

    int getDiagnosisLoopCallbackTime();

    boolean getEnable();

    List<String> getExcludeStrList();

    boolean getExperienceAbnormalReasonEnable();

    List<String> getNoVolumeStrList();

    int getSameToastGapDuration();

    int getToastGapDuration();

    List<String> getVolumeLowStrList();
}
