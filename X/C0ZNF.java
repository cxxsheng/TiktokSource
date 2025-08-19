package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZNF, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZNF implements C0ZNH {
    public final Object LIZ;
    public final MutableLiveData<Boolean> LIZIZ;

    @Override // X.C0ZNH
    public final MutableLiveData<Boolean> getPlaying() {
        return this.LIZIZ;
    }

    public C0ZNF(Object eventHub) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        this.LIZ = eventHub;
        if (eventHub instanceof IECRoomEventHub) {
            mutableLiveData = ((IECRoomEventHub) eventHub).getPlaying();
        } else if (eventHub instanceof IRoomEventHub) {
            mutableLiveData = ((IRoomEventHub) eventHub).getPlaying();
        } else {
            mutableLiveData = new MutableLiveData<>();
        }
        this.LIZIZ = mutableLiveData;
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getStopped();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getStopped();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getReleased();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getReleased();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getVideoSizeChanged();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getVideoSizeChanged();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getFirstFrame();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getFirstFrame();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getSeiUpdate();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getSeiUpdate();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getPlayComplete();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getPlayComplete();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getPlayResume();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getPlayResume();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getPlayerMute();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getPlayerMute();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getPlayPrepared();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getPlayPrepared();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getPlayerMediaError();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getPlayerMediaError();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).isSeiCropping();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).isSeiCropping();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getLiveEnd();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getLiveEnd();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getReset();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getReset();
        } else {
            new MutableLiveData();
        }
        if (eventHub instanceof IECRoomEventHub) {
            ((IECRoomEventHub) eventHub).getPlayerBlur();
        } else if (eventHub instanceof IRoomEventHub) {
            ((IRoomEventHub) eventHub).getPlayerBlur();
        } else {
            new MutableLiveData();
        }
    }
}
