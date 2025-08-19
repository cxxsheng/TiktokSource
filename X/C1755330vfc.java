package X;

import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEInterface;
import com.ss.android.vesdk.VEAudioEffectBean;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEException;
import com.ss.android.vesdk.VEMusicSRTEffectParam;
import com.ss.android.vesdk.clipparam.VEClipParam;
import com.ss.android.vesdk.clipparam.VEClipSourceParam;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VERepeatFilterParam;
import com.ss.android.vesdk.filterparam.VESlowMotionFilterParam;
import com.ss.android.vesdk.jni.TEAudioEffectInterface;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1755330vfc implements InterfaceC1755790vgM {
    public final VEEditor LIZ;
    public final TEInterface LIZIZ;
    public final TEAudioEffectInterface LIZJ;
    public int LIZLLL = -1;
    public int LJ = -1;
    public int LJFF = -1;
    public int LJI = -1;
    public int LJII = -1;
    public C1755540vfx LJIIIIZZ;
    public final C1755350vfe LJIIIZ;

    public final int LIZIZ(int i, int i2, VEBaseFilterParam vEBaseFilterParam) throws Throwable {
        boolean z;
        int iStop;
        float trackVolume;
        synchronized (this.LIZ) {
            try {
                try {
                    if (vEBaseFilterParam instanceof VERepeatFilterParam) {
                        VERepeatFilterParam vERepeatFilterParam = (VERepeatFilterParam) vEBaseFilterParam;
                        if (vERepeatFilterParam.seqIn + vERepeatFilterParam.repeatDuration > this.LIZIZ.getDuration()) {
                            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "(repeatFilterParam.seqIn + repeatFilterParam.repeatDuration) > mNativeEditor.getDuration() error");
                            return -1;
                        }
                    } else if (vEBaseFilterParam instanceof VESlowMotionFilterParam) {
                        VESlowMotionFilterParam vESlowMotionFilterParam = (VESlowMotionFilterParam) vEBaseFilterParam;
                        if (vESlowMotionFilterParam.seqIn + vESlowMotionFilterParam.slowMotionDuration > this.LIZIZ.getDuration()) {
                            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "((slowFilterParam.seqIn + slowFilterParam.slowMotionDuration) > mNativeEditor.getDuration() error");
                            return -1;
                        }
                    }
                    VEEditor.cancelCompileProbe();
                    if (this.LIZIZ.getCurState() == -20000) {
                        z = false;
                        iStop = 0;
                    } else {
                        z = true;
                        iStop = this.LIZIZ.stop();
                        if (iStop != 0 && iStop != -101) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("stopSync failed in addTimeEffect, ret=");
                            sb.append(iStop);
                            sb.append(", for filtername=");
                            sb.append(vEBaseFilterParam.filterName);
                            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
                            return -1;
                        }
                    }
                    int[] iArrAddFilters = {-1};
                    int[] iArrAddFilters2 = {-1};
                    int duration = this.LIZIZ.getDuration();
                    int i3 = i2;
                    if (vEBaseFilterParam.filterType == 25) {
                        if (vEBaseFilterParam instanceof VERepeatFilterParam) {
                            VERepeatFilterParam vERepeatFilterParam2 = (VERepeatFilterParam) vEBaseFilterParam;
                            iArrAddFilters = this.LIZIZ.addFilters(new int[]{i}, new String[]{vERepeatFilterParam2.filterName}, new int[]{0}, new int[]{duration}, new int[]{i3}, new int[]{25}, new int[]{vERepeatFilterParam2.filterDurationType});
                            this.LIZ.getResManager().mTimeMode = vERepeatFilterParam2.timeMode;
                            TEInterface tEInterface = this.LIZIZ;
                            int i4 = iArrAddFilters[0];
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append(vERepeatFilterParam2.seqIn);
                            tEInterface.setFilterParam(i4, "timeEffect seqin", StringBuilderCache.release(sb2));
                            TEInterface tEInterface2 = this.LIZIZ;
                            int i5 = iArrAddFilters[0];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("");
                            sb3.append(vERepeatFilterParam2.repeatDuration);
                            tEInterface2.setFilterParam(i5, "timeEffect repeating duration", StringBuilderCache.release(sb3));
                            TEInterface tEInterface3 = this.LIZIZ;
                            int i6 = iArrAddFilters[0];
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("");
                            sb4.append(vERepeatFilterParam2.repeatTime);
                            tEInterface3.setFilterParam(i6, "timeEffect repeating times", StringBuilderCache.release(sb4));
                            TEInterface tEInterface4 = this.LIZIZ;
                            int i7 = iArrAddFilters[0];
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("");
                            sb5.append(vERepeatFilterParam2.timeMode);
                            tEInterface4.setFilterParam(i7, "timeEffect repeating mode", StringBuilderCache.release(sb5));
                            if (this.LIZ.getResManager().mOriginalSoundTrackType == 1) {
                                iArrAddFilters2 = this.LIZIZ.addFilters(new int[]{this.LIZ.getResManager().mOriginalSoundTrackIndex}, new String[]{vERepeatFilterParam2.filterName}, new int[]{0}, new int[]{duration}, new int[]{1}, new int[]{25}, new int[]{vERepeatFilterParam2.filterDurationType});
                                TEInterface tEInterface5 = this.LIZIZ;
                                int i8 = iArrAddFilters2[0];
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("");
                                sb6.append(vERepeatFilterParam2.seqIn);
                                tEInterface5.setFilterParam(i8, "timeEffect seqin", StringBuilderCache.release(sb6));
                                TEInterface tEInterface6 = this.LIZIZ;
                                int i9 = iArrAddFilters2[0];
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("");
                                sb7.append(vERepeatFilterParam2.repeatDuration);
                                tEInterface6.setFilterParam(i9, "timeEffect repeating duration", StringBuilderCache.release(sb7));
                                TEInterface tEInterface7 = this.LIZIZ;
                                int i10 = iArrAddFilters2[0];
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("");
                                sb8.append(vERepeatFilterParam2.repeatTime);
                                tEInterface7.setFilterParam(i10, "timeEffect repeating times", StringBuilderCache.release(sb8));
                                TEInterface tEInterface8 = this.LIZIZ;
                                int i11 = iArrAddFilters2[0];
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("");
                                sb9.append(vERepeatFilterParam2.timeMode);
                                tEInterface8.setFilterParam(i11, "timeEffect repeating mode", StringBuilderCache.release(sb9));
                            }
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("TimeEffect addRepeatEffect...  trackIndex:");
                            sb10.append(i);
                            sb10.append(" trackType:");
                            sb10.append(i3);
                            sb10.append(" filterIndex:");
                            sb10.append(iArrAddFilters[0]);
                            sb10.append(" audioFilterIndex:");
                            sb10.append(iArrAddFilters2[0]);
                            sb10.append(" seqIn:");
                            sb10.append(vERepeatFilterParam2.seqIn);
                            sb10.append(" seqOut:");
                            sb10.append(vERepeatFilterParam2.seqOut);
                            sb10.append(" repeatDuration:");
                            sb10.append(vERepeatFilterParam2.repeatDuration);
                            sb10.append(" repeatTime:");
                            sb10.append(vERepeatFilterParam2.repeatTime);
                            sb10.append(" timeMode:");
                            sb10.append(vERepeatFilterParam2.timeMode);
                            C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb10));
                            C1755910vgY c1755910vgY = new C1755910vgY();
                            c1755910vgY.LIZJ("iesve_veeditor_time_effect_id", "repeat");
                            C1763960vtX.LIZJ("iesve_veeditor_time_effect", 1, c1755910vgY);
                            this.LIZ.getTEMonitorFilterMgr().getClass();
                        } else if (vEBaseFilterParam instanceof VESlowMotionFilterParam) {
                            VESlowMotionFilterParam vESlowMotionFilterParam2 = (VESlowMotionFilterParam) vEBaseFilterParam;
                            iArrAddFilters = this.LIZIZ.addFilters(new int[]{i}, new String[]{vESlowMotionFilterParam2.filterName}, new int[]{0}, new int[]{duration}, new int[]{i3}, new int[]{25}, new int[]{vESlowMotionFilterParam2.filterDurationType});
                            this.LIZ.getResManager().mTimeMode = vESlowMotionFilterParam2.timeMode;
                            TEInterface tEInterface9 = this.LIZIZ;
                            int i12 = iArrAddFilters[0];
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("");
                            sb11.append(vESlowMotionFilterParam2.seqIn);
                            tEInterface9.setFilterParam(i12, "timeEffect seqin", StringBuilderCache.release(sb11));
                            TEInterface tEInterface10 = this.LIZIZ;
                            int i13 = iArrAddFilters[0];
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("");
                            sb12.append(vESlowMotionFilterParam2.slowMotionDuration);
                            tEInterface10.setFilterParam(i13, "timeEffect slow motion duration", StringBuilderCache.release(sb12));
                            TEInterface tEInterface11 = this.LIZIZ;
                            int i14 = iArrAddFilters[0];
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append("");
                            sb13.append(vESlowMotionFilterParam2.slowMotionSpeed);
                            tEInterface11.setFilterParam(i14, "timeEffect slow motion speed", StringBuilderCache.release(sb13));
                            TEInterface tEInterface12 = this.LIZIZ;
                            int i15 = iArrAddFilters[0];
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append("");
                            sb14.append(vESlowMotionFilterParam2.timeMode);
                            tEInterface12.setFilterParam(i15, "timeEffect slow motion mode", StringBuilderCache.release(sb14));
                            if (this.LIZ.getResManager().mOriginalSoundTrackType == 1) {
                                iArrAddFilters2 = this.LIZIZ.addFilters(new int[]{this.LIZ.getResManager().mOriginalSoundTrackIndex}, new String[]{vESlowMotionFilterParam2.filterName}, new int[]{0}, new int[]{duration}, new int[]{1}, new int[]{25}, new int[]{vESlowMotionFilterParam2.filterDurationType});
                                TEInterface tEInterface13 = this.LIZIZ;
                                int i16 = iArrAddFilters2[0];
                                StringBuilder sb15 = StringBuilderCache.get();
                                sb15.append("");
                                sb15.append(vESlowMotionFilterParam2.seqIn);
                                tEInterface13.setFilterParam(i16, "timeEffect seqin", StringBuilderCache.release(sb15));
                                TEInterface tEInterface14 = this.LIZIZ;
                                int i17 = iArrAddFilters2[0];
                                StringBuilder sb16 = StringBuilderCache.get();
                                sb16.append("");
                                sb16.append(vESlowMotionFilterParam2.slowMotionDuration);
                                tEInterface14.setFilterParam(i17, "timeEffect slow motion duration", StringBuilderCache.release(sb16));
                                TEInterface tEInterface15 = this.LIZIZ;
                                int i18 = iArrAddFilters2[0];
                                StringBuilder sb17 = StringBuilderCache.get();
                                sb17.append("");
                                sb17.append(vESlowMotionFilterParam2.slowMotionSpeed);
                                tEInterface15.setFilterParam(i18, "timeEffect slow motion speed", StringBuilderCache.release(sb17));
                                TEInterface tEInterface16 = this.LIZIZ;
                                int i19 = iArrAddFilters2[0];
                                StringBuilder sb18 = StringBuilderCache.get();
                                sb18.append("");
                                sb18.append(vESlowMotionFilterParam2.timeMode);
                                tEInterface16.setFilterParam(i19, "timeEffect slow motion mode", StringBuilderCache.release(sb18));
                            }
                            StringBuilder sb19 = StringBuilderCache.get();
                            sb19.append("TimeEffect addRepeatEffect...  trackIndex:");
                            sb19.append(i);
                            sb19.append(" trackType:");
                            sb19.append(i3);
                            sb19.append(" filterIndex:");
                            sb19.append(iArrAddFilters[0]);
                            sb19.append(" audioFilterIndex:");
                            sb19.append(iArrAddFilters2[0]);
                            sb19.append(" seqIn:");
                            sb19.append(vESlowMotionFilterParam2.seqIn);
                            sb19.append(" seqOut:");
                            sb19.append(vESlowMotionFilterParam2.seqOut);
                            sb19.append(" slowMotionDuration:");
                            sb19.append(vESlowMotionFilterParam2.slowMotionDuration);
                            sb19.append(" slowMotionSpeed:");
                            sb19.append(vESlowMotionFilterParam2.slowMotionSpeed);
                            sb19.append(" timeMode:");
                            sb19.append(vESlowMotionFilterParam2.timeMode);
                            C1765120vvP.LIZ("VETimeEffectManager", StringBuilderCache.release(sb19));
                            C1755910vgY c1755910vgY2 = new C1755910vgY();
                            c1755910vgY2.LIZJ("iesve_veeditor_time_effect_id", "slow");
                            C1763960vtX.LIZJ("iesve_veeditor_time_effect", 1, c1755910vgY2);
                            this.LIZ.getTEMonitorFilterMgr().getClass();
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    VEEditor vEEditor = this.LIZ;
                    List<VEClipParam> allClips = vEEditor.getAllClips(0, vEEditor.getMasterTrackIndex());
                    ArrayList arrayList5 = new ArrayList();
                    if (this.LIZ.getResManager().mOriginalSoundTrackType == 1) {
                        VEEditor vEEditor2 = this.LIZ;
                        arrayList5.addAll(vEEditor2.getAllClips(1, vEEditor2.getResManager().mOriginalSoundTrackIndex));
                        trackVolume = this.LIZIZ.getTrackVolume(1, this.LIZ.getResManager().mOriginalSoundTrackIndex, 0);
                    } else {
                        trackVolume = 0.0f;
                    }
                    float trackVolume2 = this.LIZIZ.getTrackVolume(0, this.LIZ.getMasterTrackIndex(), 0);
                    StringBuilder sb20 = StringBuilderCache.get();
                    sb20.append("addTimeEffect mOriginalSoundTrackType=");
                    sb20.append(this.LIZ.getResManager().mOriginalSoundTrackType);
                    sb20.append(" mOriginalSoundTrackIndex=");
                    sb20.append(this.LIZ.getResManager().mOriginalSoundTrackIndex);
                    sb20.append(" originalAudio.size=");
                    sb20.append(arrayList5.size());
                    sb20.append(" videoVolume=");
                    sb20.append(trackVolume2);
                    sb20.append(" audioVolume=");
                    sb20.append(trackVolume);
                    C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb20));
                    this.LJIIIZ.LIZ(iArrAddFilters2[0], allClips, arrayList5, vEBaseFilterParam, arrayList, arrayList2, arrayList3, arrayList4);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        VEClipParam vEClipParam = (VEClipParam) it.next();
                        VEClipSourceParam vEClipSourceParam = new VEClipSourceParam();
                        vEClipSourceParam.clipFilePath = vEClipParam.path;
                        vEClipSourceParam.sourceType = 0;
                        VEClipTimelineParam vEClipTimelineParam = new VEClipTimelineParam();
                        vEClipTimelineParam.trimIn = vEClipParam.trimIn;
                        vEClipTimelineParam.trimOut = vEClipParam.trimOut;
                        vEClipTimelineParam.speed = vEClipParam.speed;
                        StringBuilder sb21 = StringBuilderCache.get();
                        sb21.append("addTimeEffect insertVideoClip =");
                        sb21.append(vEClipParam.toString());
                        C1765120vvP.LJI("VETimeEffectManager", StringBuilderCache.release(sb21));
                        try {
                            i3 = i3;
                            int iInsertClip = this.LIZIZ.insertClip(i3, this.LIZ.getMasterTrackIndex(), vEClipParam.clipIndex, vEClipSourceParam, vEClipTimelineParam);
                            if (iInsertClip < 0) {
                                StringBuilder sb22 = StringBuilderCache.get();
                                sb22.append("addTimeEffect insertVideoClip failed, ret = ");
                                sb22.append(iInsertClip);
                                sb22.append(" clipParam=");
                                sb22.append(vEClipParam.toString());
                                C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb22));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                    VEClipTimelineParam[] vEClipTimelineParamArr = new VEClipTimelineParam[arrayList2.size()];
                    int[] iArr = new int[arrayList2.size()];
                    for (int i20 = 0; i20 < arrayList2.size(); i20++) {
                        VEClipTimelineParam vEClipTimelineParam2 = new VEClipTimelineParam();
                        vEClipTimelineParamArr[i20] = vEClipTimelineParam2;
                        vEClipTimelineParam2.trimIn = ((VEClipParam) arrayList2.get(i20)).trimIn;
                        vEClipTimelineParamArr[i20].trimOut = ((VEClipParam) arrayList2.get(i20)).trimOut;
                        vEClipTimelineParamArr[i20].speed = ((VEClipParam) arrayList2.get(i20)).speed;
                        iArr[i20] = ((VEClipParam) arrayList2.get(i20)).clipIndex;
                        TEInterface tEInterface17 = this.LIZIZ;
                        int masterTrackIndex = this.LIZ.getMasterTrackIndex();
                        int i21 = iArr[i20];
                        StringBuilder sb23 = StringBuilderCache.get();
                        sb23.append("");
                        sb23.append(((VEClipParam) arrayList2.get(i20)).clipRotate);
                        tEInterface17.setClipAttr(0, masterTrackIndex, i21, "clip rotate", StringBuilderCache.release(sb23));
                        StringBuilder sb24 = StringBuilderCache.get();
                        sb24.append("addTimeEffect updateVideoClip =");
                        sb24.append(((VEClipParam) arrayList2.get(i20)).toString());
                        C1765120vvP.LJI("VETimeEffectManager", StringBuilderCache.release(sb24));
                    }
                    int iUpdateClipsTimelineParam = this.LIZIZ.updateClipsTimelineParam(0, this.LIZ.getMasterTrackIndex(), iArr, vEClipTimelineParamArr);
                    if (iStop < 0) {
                        StringBuilder sb25 = StringBuilderCache.get();
                        sb25.append("addTimeEffect updateClipsTimelineParam failed, ret = ");
                        sb25.append(iUpdateClipsTimelineParam);
                        C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb25));
                    }
                    if (this.LIZ.getResManager().mOriginalSoundTrackType == 1 && arrayList5.size() > 0) {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            VEClipParam vEClipParam2 = (VEClipParam) it2.next();
                            VEClipSourceParam vEClipSourceParam2 = new VEClipSourceParam();
                            vEClipSourceParam2.clipFilePath = vEClipParam2.path;
                            vEClipSourceParam2.sourceType = 0;
                            VEClipTimelineParam vEClipTimelineParam3 = new VEClipTimelineParam();
                            vEClipTimelineParam3.trimIn = vEClipParam2.trimIn;
                            vEClipTimelineParam3.trimOut = vEClipParam2.trimOut;
                            vEClipTimelineParam3.speed = vEClipParam2.speed;
                            StringBuilder sb26 = StringBuilderCache.get();
                            sb26.append("addTimeEffect insertAudioClip =");
                            sb26.append(vEClipParam2.toString());
                            C1765120vvP.LJI("VETimeEffectManager", StringBuilderCache.release(sb26));
                            int iInsertClip2 = this.LIZIZ.insertClip(1, this.LIZ.getResManager().mOriginalSoundTrackIndex, vEClipParam2.clipIndex, vEClipSourceParam2, vEClipTimelineParam3);
                            if (iInsertClip2 < 0) {
                                StringBuilder sb27 = StringBuilderCache.get();
                                sb27.append("addTimeEffect insertAudioClip failed, ret = ");
                                sb27.append(iInsertClip2);
                                sb27.append(" clipParam=");
                                sb27.append(vEClipParam2.toString());
                                C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb27));
                            }
                        }
                        VEClipTimelineParam[] vEClipTimelineParamArr2 = new VEClipTimelineParam[arrayList4.size()];
                        int[] iArr2 = new int[arrayList4.size()];
                        for (int i22 = 0; i22 < arrayList4.size(); i22++) {
                            VEClipTimelineParam vEClipTimelineParam4 = new VEClipTimelineParam();
                            vEClipTimelineParamArr2[i22] = vEClipTimelineParam4;
                            vEClipTimelineParam4.trimIn = ((VEClipParam) arrayList4.get(i22)).trimIn;
                            vEClipTimelineParamArr2[i22].trimOut = ((VEClipParam) arrayList4.get(i22)).trimOut;
                            vEClipTimelineParamArr2[i22].speed = ((VEClipParam) arrayList4.get(i22)).speed;
                            iArr2[i22] = ((VEClipParam) arrayList4.get(i22)).clipIndex;
                            StringBuilder sb28 = StringBuilderCache.get();
                            sb28.append("addTimeEffect updateAudioClip =");
                            sb28.append(((VEClipParam) arrayList4.get(i22)).toString());
                            C1765120vvP.LJI("VETimeEffectManager", StringBuilderCache.release(sb28));
                        }
                        int iUpdateClipsTimelineParam2 = this.LIZIZ.updateClipsTimelineParam(1, this.LIZ.getResManager().mOriginalSoundTrackIndex, iArr2, vEClipTimelineParamArr2);
                        if (iUpdateClipsTimelineParam2 < 0) {
                            StringBuilder sb29 = StringBuilderCache.get();
                            sb29.append("addTimeEffect updateAudioClip failed, ret = ");
                            sb29.append(iUpdateClipsTimelineParam2);
                            C1765120vvP.LIZJ("VETimeEffectManager", StringBuilderCache.release(sb29));
                        }
                    }
                    SparseArray sparseArray = this.LIZ.getResManager().mOriginalSoundTrackIndex > 0 ? new SparseArray() : null;
                    for (int i23 = 0; i23 < this.LIZ.getResManager().mOriginalSoundTrackIndex; i23++) {
                        sparseArray.put(i23, Float.valueOf(this.LIZ.getVolume(i23, 1, 0)));
                    }
                    this.LIZIZ.setTrackVolume(0, this.LIZ.getMasterTrackIndex(), trackVolume2);
                    if (this.LIZ.getResManager().mOriginalSoundTrackType == 1) {
                        this.LIZIZ.setTrackVolume(1, this.LIZ.getResManager().mOriginalSoundTrackIndex, trackVolume);
                    }
                    for (int i24 = 0; i24 < this.LIZ.getResManager().mOriginalSoundTrackIndex; i24++) {
                        this.LIZIZ.setTrackVolume(1, i24, ((Float) sparseArray.get(i24)).floatValue());
                    }
                    TEInterface tEInterface18 = this.LIZIZ;
                    tEInterface18.setTimeRange(0, tEInterface18.getDuration(), 1);
                    if (z) {
                        this.LIZIZ.createTimeline();
                        this.LIZIZ.prepareEngine(0);
                    }
                    return iArrAddFilters[0];
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final void LJFF() {
        try {
            int outPoint = this.LIZ.getOutPoint();
            int[] iArrAddFilters = this.LIZIZ.addFilters(new int[]{0, 0, 0}, new String[]{"color filter", "effect hdr filter", "lens hdr filter"}, new int[]{0, 0, 0}, new int[]{outPoint, outPoint, outPoint}, new int[]{0, 0, 0}, new int[]{7, 16, 33}, new int[]{1, 0, 0});
            this.LIZLLL = iArrAddFilters[0];
            this.LJ = iArrAddFilters[1];
            this.LJFF = iArrAddFilters[2];
            this.LIZ.updateMVFiltersInternal(iArrAddFilters);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFilterInvoker", "initFiltersInternal", "java/lang/NullPointerException", ProfileManager.VERSION);
            throw new VEException(-1, "init failed: VESDK need to be init");
        }
    }

    public C1755330vfc(VEEditor vEEditor) {
        this.LIZ = vEEditor;
        TEInterface internalNativeEditor = vEEditor.getInternalNativeEditor();
        this.LIZIZ = internalNativeEditor;
        this.LIZJ = new TEAudioEffectInterface(internalNativeEditor.getNativeHandler());
        this.LJIIIZ = new C1755350vfe();
    }

    public final int LJIIJ(String str, float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectHDRFilter filterPath=");
        sb.append(str);
        sb.append(", intensity=");
        sb.append(f);
        C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        return LJIIIZ(1, str, f);
    }

    public final int LJIIJJI(double d, String str) {
        synchronized (this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLensHDRFilter modelPath = ");
            sb.append(str);
            sb.append(", intensity = ");
            sb.append(d);
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            if (str != null && !str.equals("")) {
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "compileProbe setLensHDRFilter modelPath = null");
                VEEditor.cancelCompileProbe();
            }
            int i = this.LJFF;
            if (i < 0) {
                return -105;
            }
            if (d < 0.0d || str == null) {
                str = "";
                d = 0.0d;
            }
            this.LIZIZ.setFilterParam(i, "lens hdr model path", str);
            TEInterface tEInterface = this.LIZIZ;
            int i2 = this.LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(d);
            tEInterface.setFilterParam(i2, "lens hdr indensity", StringBuilderCache.release(sb2));
            return 0;
        }
    }

    public final int LJIIL(VEMusicSRTEffectParam vEMusicSRTEffectParam, boolean z) {
        TEInterface tEInterface = this.LIZIZ;
        if (tEInterface != null) {
            if (this.LJII <= 0) {
                this.LJII = tEInterface.addFilters(new int[]{0}, new String[]{"music srt effect filter"}, new int[]{0}, new int[]{this.LIZ.getOutPoint()}, new int[]{0}, new int[]{10})[0];
            }
            return this.LIZIZ.setFilterParam(this.LJII, "music srt effect para", vEMusicSRTEffectParam) + this.LIZIZ.setFilterParam(this.LJII, "music srt use composer", String.valueOf(z));
        }
        return -1;
    }

    public final void LJI(int i, VEAudioEffectBean vEAudioEffectBean) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioEffectParam... ");
        sb.append(vEAudioEffectBean.toString());
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        TEInterface tEInterface = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(vEAudioEffectBean.type);
        tEInterface.setFilterParam(i, "audioEffectType", StringBuilderCache.release(sb2));
        TEInterface tEInterface2 = this.LIZIZ;
        boolean z = vEAudioEffectBean.formatShiftOn;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        tEInterface2.setFilterParam(i, "formatShiftOn", str);
        TEInterface tEInterface3 = this.LIZIZ;
        if (!vEAudioEffectBean.smoothOn) {
            str2 = "0";
        }
        tEInterface3.setFilterParam(i, "smoothOn", str2);
        TEInterface tEInterface4 = this.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        sb3.append(vEAudioEffectBean.processChMode);
        tEInterface4.setFilterParam(i, "processChMode", StringBuilderCache.release(sb3));
        TEInterface tEInterface5 = this.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("");
        sb4.append(vEAudioEffectBean.transientDetectMode);
        tEInterface5.setFilterParam(i, "transientDetectMode", StringBuilderCache.release(sb4));
        TEInterface tEInterface6 = this.LIZIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("");
        sb5.append(vEAudioEffectBean.phaseResetMode);
        tEInterface6.setFilterParam(i, "phaseResetMode", StringBuilderCache.release(sb5));
        TEInterface tEInterface7 = this.LIZIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("");
        sb6.append(vEAudioEffectBean.phaseAdjustMethod);
        tEInterface7.setFilterParam(i, "phaseAdjustMethod", StringBuilderCache.release(sb6));
        TEInterface tEInterface8 = this.LIZIZ;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("");
        sb7.append(vEAudioEffectBean.windowMode);
        tEInterface8.setFilterParam(i, "windowMode", StringBuilderCache.release(sb7));
        TEInterface tEInterface9 = this.LIZIZ;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("");
        sb8.append(vEAudioEffectBean.pitchTunerMode);
        tEInterface9.setFilterParam(i, "pitchTunerMode", StringBuilderCache.release(sb8));
        TEInterface tEInterface10 = this.LIZIZ;
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("");
        sb9.append(vEAudioEffectBean.blockSize);
        tEInterface10.setFilterParam(i, "blockSize", StringBuilderCache.release(sb9));
        TEInterface tEInterface11 = this.LIZIZ;
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("");
        sb10.append(vEAudioEffectBean.centtone);
        tEInterface11.setFilterParam(i, "centtone", StringBuilderCache.release(sb10));
        TEInterface tEInterface12 = this.LIZIZ;
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("");
        sb11.append(vEAudioEffectBean.semiton);
        tEInterface12.setFilterParam(i, "semiton", StringBuilderCache.release(sb11));
        TEInterface tEInterface13 = this.LIZIZ;
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("");
        sb12.append(vEAudioEffectBean.octative);
        tEInterface13.setFilterParam(i, "octative", StringBuilderCache.release(sb12));
        TEInterface tEInterface14 = this.LIZIZ;
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("");
        sb13.append(vEAudioEffectBean.speedRatio);
        tEInterface14.setFilterParam(i, "speedRatio", StringBuilderCache.release(sb13));
    }

    public final int LJIIIZ(int i, String str, float f) {
        int i2;
        synchronized (this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setEffectHDRFilter type=");
            sb.append(i);
            sb.append(", filterPath=");
            sb.append(str);
            sb.append(", intensity=");
            sb.append(f);
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
            int i3 = this.LJ;
            if (i3 < 0) {
                return -105;
            }
            if (f >= 0.0f && str != null) {
                if (f > 1.0f) {
                    f = 1.0f;
                }
            } else {
                str = "";
                f = 0.0f;
            }
            TEInterface tEInterface = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(i);
            tEInterface.setFilterParam(i3, "effect hdr type", StringBuilderCache.release(sb2));
            this.LIZIZ.setFilterParam(this.LJ, "effect hdr res path", str);
            TEInterface tEInterface2 = this.LIZIZ;
            int i4 = this.LJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(f);
            tEInterface2.setFilterParam(i4, "effect hdr intensity", StringBuilderCache.release(sb3));
            if (str.length() > 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            C1763960vtX.LIZJ("iesve_veeditor_set_effect_hdr", i2, null);
            return 0;
        }
    }

    public final int LIZLLL(int i, int i2, int i3, VEAudioEffectBean vEAudioEffectBean) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioEffect... TrackIndex ");
        sb.append(i);
        sb.append(", type ");
        sb.append(i2);
        sb.append(", in ");
        sb.append(i3);
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        VEEditor.cancelCompileProbe();
        int[] iArrAddFilters = this.LIZIZ.addFilters(new int[]{i}, new String[]{"audio effect"}, new int[]{i3}, new int[]{this.LIZIZ.getDuration()}, new int[]{i2}, new int[]{1});
        int i4 = iArrAddFilters[0];
        this.LJI = i4;
        LJI(i4, vEAudioEffectBean);
        return iArrAddFilters[0];
    }

    public final int LJII(String str, float f, boolean z, boolean z2) {
        synchronized (this.LIZ) {
            C1765120vvP.LJI("VEEditor_VEFilterInvoker", "setColorFilter normal...");
            if (this.LIZLLL < 0) {
                C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", "setColorFilter... mColorFilterIndex error.");
                return -105;
            }
            if (f >= 0.0f && str != null) {
                if (f > 1.0f) {
                    f = 1.0f;
                }
                if (this.LJIIIIZZ == null) {
                    this.LJIIIIZZ = new C1755540vfx();
                }
                if (!z2 && str.equals(this.LJIIIIZZ.LIZ) && this.LJIIIIZZ.LIZIZ.length() == 0) {
                    C1755540vfx c1755540vfx = this.LJIIIIZZ;
                    if (c1755540vfx.LIZLLL == f && c1755540vfx.LIZJ == 1.0f && c1755540vfx.LJFF == z) {
                        return 0;
                    }
                }
                C1755540vfx c1755540vfx2 = this.LJIIIIZZ;
                c1755540vfx2.LIZ = str;
                c1755540vfx2.LIZIZ = "";
                c1755540vfx2.LIZJ = 1.0f;
                c1755540vfx2.LIZLLL = f;
                c1755540vfx2.LJ = f;
                c1755540vfx2.LJFF = z;
                this.LIZIZ.setFilterParam(this.LIZLLL, "left filter", str);
                this.LIZIZ.setFilterParam(this.LIZLLL, "use filter res intensity", String.valueOf(z));
                TEInterface tEInterface = this.LIZIZ;
                int i = this.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(f);
                tEInterface.setFilterParam(i, "left filter intensity", StringBuilderCache.release(sb));
                this.LIZIZ.setFilterParam(this.LIZLLL, "right filter", "");
                this.LIZIZ.setFilterParam(this.LIZLLL, "filter position", "1.0");
                C1755910vgY c1755910vgY = new C1755910vgY();
                String str2 = "";
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split(File.separator);
                    if (strArrSplit.length > 0) {
                        str2 = strArrSplit[strArrSplit.length - 1];
                    }
                }
                c1755910vgY.LIZJ("iesve_veeditor_set_filter_click_filter_id", str2);
                C1763960vtX.LIZJ("iesve_veeditor_set_filter_click", 1, c1755910vgY);
                C1763970vtY.LJI(1, "te_composition_filter_id", str);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("filterPath", str);
                    jSONObject.put("intensity", String.valueOf(f));
                    jSONObject.put("tag", "setColorFilter");
                    C1765520vw3.onEvent("vesdk_event_editor_color_filter", jSONObject, "business");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFilterInvoker", "setColorFilter", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                return 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setColorFilter... param error. intensity = ");
            sb2.append(f);
            sb2.append(", filterPath = ");
            sb2.append(str);
            C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb2));
            return -100;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c1 A[Catch: all -> 0x0131, TryCatch #0 {, blocks: (B:4:0x0009, B:5:0x0035, B:14:0x0079, B:16:0x0083, B:21:0x009b, B:29:0x00bd, B:31:0x00c1, B:33:0x00cc, B:34:0x00d2, B:38:0x00d8, B:40:0x00de, B:42:0x00e2, B:46:0x00e8, B:48:0x00ec, B:50:0x00ee, B:52:0x0122, B:53:0x012d, B:54:0x012f, B:24:0x00a9, B:18:0x008a), top: B:59:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00de A[Catch: all -> 0x0131, TryCatch #0 {, blocks: (B:4:0x0009, B:5:0x0035, B:14:0x0079, B:16:0x0083, B:21:0x009b, B:29:0x00bd, B:31:0x00c1, B:33:0x00cc, B:34:0x00d2, B:38:0x00d8, B:40:0x00de, B:42:0x00e2, B:46:0x00e8, B:48:0x00ec, B:50:0x00ee, B:52:0x0122, B:53:0x012d, B:54:0x012f, B:24:0x00a9, B:18:0x008a), top: B:59:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0122 A[Catch: all -> 0x0131, TryCatch #0 {, blocks: (B:4:0x0009, B:5:0x0035, B:14:0x0079, B:16:0x0083, B:21:0x009b, B:29:0x00bd, B:31:0x00c1, B:33:0x00cc, B:34:0x00d2, B:38:0x00d8, B:40:0x00de, B:42:0x00e2, B:46:0x00e8, B:48:0x00ec, B:50:0x00ee, B:52:0x0122, B:53:0x012d, B:54:0x012f, B:24:0x00a9, B:18:0x008a), top: B:59:0x0009, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZJ(int r22, int r23, com.ss.android.vesdk.filterparam.VEBaseFilterParam r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1755330vfc.LIZJ(int, int, com.ss.android.vesdk.filterparam.VEBaseFilterParam, int, int):int");
    }

    public final int LJ(int i, String str, int i2, int i3, String str2) throws JSONException {
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableFilterEffectWithTag... ");
        sb.append(i);
        sb.append(" ");
        C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        if (i >= 0 && i <= this.LIZIZ.getDuration() && !TextUtils.isEmpty(str)) {
            VEEditor.cancelCompileProbe();
            int duration = this.LIZIZ.getDuration();
            String str4 = "";
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2;
            }
            TEInterface tEInterface = this.LIZIZ;
            this.LIZ.getBusinessManager().getClass();
            int[] iArrAddFilters = tEInterface.addFilters(new int[]{0}, new String[]{"video effect"}, new int[]{i}, new int[]{duration}, new int[]{0}, new int[]{8});
            this.LIZIZ.setFilterParam(iArrAddFilters[0], "effect res path", str);
            this.LIZIZ.setFilterParam(iArrAddFilters[0], "effect sticker tag", str3);
            TEInterface tEInterface2 = this.LIZIZ;
            int i4 = iArrAddFilters[0];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i2);
            sb2.append("");
            tEInterface2.setFilterParam(i4, "effect sticker id", StringBuilderCache.release(sb2));
            TEInterface tEInterface3 = this.LIZIZ;
            int i5 = iArrAddFilters[0];
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i3);
            sb3.append("");
            tEInterface3.setFilterParam(i5, "effect req id", StringBuilderCache.release(sb3));
            C1755910vgY c1755910vgY = new C1755910vgY();
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(File.separator);
                if (strArrSplit.length > 0) {
                    str4 = strArrSplit[strArrSplit.length - 1];
                }
            }
            c1755910vgY.LIZJ("iesve_veeditor_filter_effect_id", str4);
            C1763960vtX.LIZJ("iesve_veeditor_filter_effect", 1, c1755910vgY);
            C0IPX c0ipx = new C0IPX();
            c0ipx.LIZ = str;
            c0ipx.LIZIZ = i;
            this.LIZ.getTEMonitorFilterMgr().LIZ(iArrAddFilters[0], c0ipx);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("seqIn", i);
                jSONObject.put("stickerId", str4);
                jSONObject.put("effectTag", str2);
                jSONObject.put("filterIndex", iArrAddFilters[0]);
                C1765520vw3.onEvent("vesdk_event_editor_filter_effect", jSONObject, "business");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.VEFilterInvoker", "enableFilterEffectWithTag", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return iArrAddFilters[0];
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("enableFilterEffectWithTag... error. seqIn = ");
        sb4.append(i);
        sb4.append(", effectPath = ");
        sb4.append(str);
        C1765120vvP.LIZJ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb4));
        return -100;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIIIZZ(java.lang.String r8, java.lang.String r9, float r10, float r11, boolean r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1755330vfc.LJIIIIZZ(java.lang.String, java.lang.String, float, float, boolean):int");
    }

    public final int[] LIZ(int[] iArr, int[] iArr2, String[] strArr, int[] iArr3, int[] iArr4, String[] strArr2) {
        if (iArr != null && iArr.length > 0 && iArr2 != null && iArr2.length > 0 && strArr2 != null && strArr2.length > 0 && strArr != null && strArr.length > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addFilterEffectsWithTag: in ");
            sb.append(iArr[0]);
            sb.append(", out ");
            sb.append(iArr2[0]);
            sb.append(", tag ");
            sb.append(strArr2[0]);
            sb.append(", path ");
            sb.append(strArr[0]);
            C1765120vvP.LJIIIIZZ("VEEditor_VEFilterInvoker", StringBuilderCache.release(sb));
        }
        int iMax = 0;
        for (int i = 0; i < strArr2.length; i++) {
            if ("FreezeFrame".equals(strArr2[i])) {
                iMax = Math.max(iMax, iArr2[i]);
            }
        }
        this.LIZ.expandTimeline(iMax);
        int length = iArr.length;
        int[] iArr5 = new int[length];
        int[] iArr6 = new int[length];
        int[] iArr7 = new int[length];
        String[] strArr3 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            this.LIZ.getBusinessManager().getClass();
            iArr5[i2] = 0;
            iArr6[i2] = 0;
            strArr3[i2] = "filter effect";
            iArr7[i2] = 8;
        }
        int[] iArrAddFilters = this.LIZIZ.addFilters(iArr5, strArr3, iArr, iArr2, iArr6, iArr7);
        if (length != iArrAddFilters.length) {
            int[] iArr8 = new int[length];
            Arrays.fill(iArr8, -1);
            return iArr8;
        }
        for (int i3 = 0; i3 < length; i3++) {
            this.LIZIZ.setFilterParam(iArrAddFilters[i3], "effect res path", strArr[i3]);
            TEInterface tEInterface = this.LIZIZ;
            int i4 = iArrAddFilters[i3];
            String str = strArr2[i3];
            if (str == null) {
                str = "";
            }
            tEInterface.setFilterParam(i4, "effect sticker tag", str);
            TEInterface tEInterface2 = this.LIZIZ;
            int i5 = iArrAddFilters[i3];
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iArr3[i3]);
            sb2.append("");
            tEInterface2.setFilterParam(i5, "effect sticker id", StringBuilderCache.release(sb2));
            TEInterface tEInterface3 = this.LIZIZ;
            int i6 = iArrAddFilters[i3];
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(iArr4[i3]);
            sb3.append("");
            tEInterface3.setFilterParam(i6, "effect req id", StringBuilderCache.release(sb3));
            C0IPX c0ipx = new C0IPX();
            c0ipx.LIZ = strArr[i3];
            int i7 = iArr[i3];
            c0ipx.LIZIZ = i7;
            c0ipx.LIZJ = iArr2[i3] - i7;
            this.LIZ.getTEMonitorFilterMgr().LIZ(iArrAddFilters[i3], c0ipx);
        }
        return iArrAddFilters;
    }
}
