package com.bytedance.android.live.broadcast.utils;

import X.C182W;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class ActionHandler {
    public final int LIZ;
    public final AnnounceSettingViewModel LIZIZ;
    public C182W LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public abstract String LIZ();

    public abstract void LIZIZ(AnnouncementApi.AppointmentActionResponse appointmentActionResponse);

    public ActionHandler(int i, AnnounceSettingViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZ = i;
        this.LIZIZ = vm;
        this.LIZLLL = 9;
        this.LJ = 11;
        this.LJFF = 12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0103, code lost:
    
        if (1 == 0) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C212785188u r31, java.lang.String r32, long r33) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.utils.ActionHandler.LIZJ(X.188u, java.lang.String, long):void");
    }
}
