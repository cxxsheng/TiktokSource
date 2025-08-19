package com.bytedance.android.livesdk.chatroom.event;

import android.os.Bundle;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;

/* loaded from: classes34.dex */
public class LiveEvent {
    public final int LIZ;
    public final boolean LIZIZ;
    public IRoom LIZJ;
    public IBaseLiveMessage LIZLLL;
    public Bundle LJ;
    public HashMap<String, String> LJFF;
    public String LJI = "";

    public int getAction() {
        return this.LIZ;
    }

    public Bundle getData() {
        return this.LJ;
    }

    public HashMap<String, String> getExtra() {
        return this.LJFF;
    }

    public IBaseLiveMessage getMessage() {
        return this.LIZLLL;
    }

    public IRoom getRoom() {
        return this.LIZJ;
    }

    public boolean isFromLongPress() {
        return this.LIZIZ;
    }

    public void setData(Bundle bundle) {
        this.LJ = bundle;
    }

    public void setExtra(HashMap<String, String> map) {
        this.LJFF = map;
    }

    public void setMessage(IBaseLiveMessage iBaseLiveMessage) {
        this.LIZLLL = iBaseLiveMessage;
    }

    public void setRoom(IRoom iRoom) {
        this.LIZJ = iRoom;
    }

    public LiveEvent(int i) {
        this.LIZ = i;
    }

    public LiveEvent(int i, IRoom iRoom) {
        this.LIZ = i;
        this.LIZJ = iRoom;
    }

    public LiveEvent(int i, IRoom iRoom, boolean z) {
        this.LIZ = i;
        this.LIZJ = iRoom;
        this.LIZIZ = z;
    }
}
