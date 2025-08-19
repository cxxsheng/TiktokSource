package X;

import Y.AObjectS156S0100000_18;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.FuncNoticeType;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0TBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC746870TBi extends InterfaceC383470Ety {
    void AZ0();

    void F30(Pair<PermissionWrapper, ? extends C1FTD> pair);

    void Ib();

    void JH0(AObjectS156S0100000_18 aObjectS156S0100000_18);

    LiveData<Pair<PermissionWrapper, C1FTD>> Lq0();

    void RZ();

    MutableLiveData<Boolean> Sa();

    void Uv0();

    void ei0(FuncNoticeType funcNoticeType);

    <T> void hG0(Class<T> cls, Function1<? super T, Unit> function1);

    void hd1(boolean z);

    void hh1(AnchorTransData anchorTransData);

    MutableLiveData<Boolean> isPoiAdd();

    boolean j3();

    void mm0(AVChallenge aVChallenge, boolean z);

    void onSaveDraft(PublishOutput publishOutput);

    void qm(long j, Function1<? super Long, Unit> function1);

    AnchorTransData vk1();
}
