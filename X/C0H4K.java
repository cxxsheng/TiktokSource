package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.abrmodule.ISegmentInfo;
import com.bytedance.vcloud.abrmodule.ISegmentItem;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ttvideoengine.utils.TTHelper;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0H4K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H4K implements ISegmentInfo {
    public static boolean LJIIIIZZ;
    public static Class<?> LJIIIZ;
    public static Method LJIIJ;
    public static Method LJIIJJI;
    public static Method LJIIL;
    public static Method LJIILIIL;
    public static Method LJIILJJIL;
    public static Method LJIILL;
    public static Method LJIILLIIL;
    public final Object LIZ;
    public final boolean LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public Long LJI;
    public String LJII;

    @Override // com.bytedance.vcloud.abrmodule.ISegmentInfo
    public final long getBitrate() {
        Method method;
        Long l = this.LJI;
        if (l != null) {
            return l.longValue();
        }
        long jLongValue = -1;
        if (this.LIZIZ && (method = LJIILJJIL) != null) {
            try {
                Long l2 = (Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
                this.LJI = l2;
                jLongValue = l2.longValue();
                return jLongValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.abr.SegmentInfo", "getBitrate", "java/lang/Exception", ProfileManager.VERSION);
                this.LJI = Long.valueOf(jLongValue);
            }
        }
        return jLongValue;
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentInfo
    public final int getEndIndex() {
        Method method;
        Integer num = this.LJFF;
        if (num != null) {
            return num.intValue();
        }
        if (!this.LIZIZ || (method = LJIILIIL) == null) {
            return 0;
        }
        try {
            Integer num2 = (Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
            this.LJFF = num2;
            return num2.intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.abr.SegmentInfo", "getEndIndex", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentInfo
    public final String getFileId() {
        Method method;
        String str = this.LJII;
        if (str != null) {
            return str;
        }
        if (this.LIZIZ && (method = LJIILL) != null) {
            try {
                this.LJII = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.abr.SegmentInfo", "getFileId", "java/lang/Exception", ProfileManager.VERSION);
                this.LJII = null;
            }
        }
        return this.LJII;
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentInfo
    public final int getMediaType() {
        Method method;
        Integer num = this.LIZJ;
        if (num != null) {
            return num.intValue();
        }
        int iIntValue = -1;
        if (this.LIZIZ && (method = LJIIJ) != null) {
            try {
                Integer num2 = (Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
                this.LIZJ = num2;
                iIntValue = num2.intValue();
                return iIntValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.abr.SegmentInfo", "gmedty", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZJ = Integer.valueOf(iIntValue);
            }
        }
        return iIntValue;
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentInfo
    public final int getStartIndex() {
        Method method;
        Integer num = this.LJ;
        if (num != null) {
            return num.intValue();
        }
        if (!this.LIZIZ || (method = LJIIL) == null) {
            return 0;
        }
        try {
            Integer num2 = (Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
            this.LJ = num2;
            return num2.intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.abr.SegmentInfo", "getStartIndex", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentInfo
    public final int getTotalNum() {
        Method method;
        Integer num = this.LIZLLL;
        if (num != null) {
            return num.intValue();
        }
        int iIntValue = -1;
        if (this.LIZIZ && (method = LJIIJJI) != null) {
            try {
                Integer num2 = (Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
                this.LIZLLL = num2;
                iIntValue = num2.intValue();
                return iIntValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.abr.SegmentInfo", "getTotalNum", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZLLL = Integer.valueOf(iIntValue);
            }
        }
        return iIntValue;
    }

    @Override // com.bytedance.vcloud.abrmodule.ISegmentInfo
    public final List<? extends ISegmentItem> getItems() {
        ArrayList arrayList = new ArrayList();
        if (this.LIZIZ && LJIILLIIL != null) {
            for (int i = 0; getStartIndex() + i <= getEndIndex(); i++) {
                try {
                    final Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJIILLIIL, this.LIZ, new Object[]{Integer.valueOf(i)});
                    arrayList.add(new ISegmentItem(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke) { // from class: X.0H4L
                        public static boolean LJII;
                        public static Class<?> LJIIIIZZ;
                        public static Method LJIIIZ;
                        public static Method LJIIJ;
                        public static Method LJIIJJI;
                        public static Method LJIIL;
                        public static Method LJIILIIL;
                        public final Object LIZ;
                        public final boolean LIZIZ;
                        public Integer LIZJ;
                        public Long LIZLLL;
                        public Long LJ;
                        public Long LJFF;
                        public Long LJI;

                        @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
                        public final long getDuration() {
                            Method method;
                            Long l = this.LJFF;
                            if (l != null) {
                                return l.longValue();
                            }
                            long jLongValue = -1;
                            if (this.LIZIZ && (method = LJIIL) != null) {
                                try {
                                    Long l2 = (Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
                                    this.LJFF = l2;
                                    jLongValue = l2.longValue();
                                    return jLongValue;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.tt.abr.seg", "gdu", "java/lang/Exception", ProfileManager.VERSION);
                                    this.LJFF = Long.valueOf(jLongValue);
                                }
                            }
                            return jLongValue;
                        }

                        @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
                        public final int getIndex() {
                            Method method;
                            Integer num = this.LIZJ;
                            if (num != null) {
                                return num.intValue();
                            }
                            int iIntValue = -1;
                            if (this.LIZIZ && (method = LJIIIZ) != null) {
                                try {
                                    Integer num2 = (Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
                                    this.LIZJ = num2;
                                    iIntValue = num2.intValue();
                                    return iIntValue;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.tt.abr.seg", "gind", "java/lang/Exception", ProfileManager.VERSION);
                                    this.LIZJ = Integer.valueOf(iIntValue);
                                }
                            }
                            return iIntValue;
                        }

                        @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
                        public final long getOffset() {
                            Method method;
                            Long l = this.LIZLLL;
                            if (l != null) {
                                return l.longValue();
                            }
                            long jLongValue = -1;
                            if (this.LIZIZ && (method = LJIIJ) != null) {
                                try {
                                    Long l2 = (Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
                                    this.LIZLLL = l2;
                                    jLongValue = l2.longValue();
                                    return jLongValue;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.tt.abr.seg", "goff1", "java/lang/Exception", ProfileManager.VERSION);
                                    this.LIZLLL = Long.valueOf(jLongValue);
                                }
                            }
                            return jLongValue;
                        }

                        @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
                        public final long getSize() {
                            Method method;
                            Long l = this.LJI;
                            if (l != null) {
                                return l.longValue();
                            }
                            long jLongValue = -1;
                            if (this.LIZIZ && (method = LJIILIIL) != null) {
                                try {
                                    Long l2 = (Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
                                    this.LJI = l2;
                                    jLongValue = l2.longValue();
                                    return jLongValue;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.tt.abr.seg", "gsi", "java/lang/Exception", ProfileManager.VERSION);
                                    this.LJI = Long.valueOf(jLongValue);
                                }
                            }
                            return jLongValue;
                        }

                        @Override // com.bytedance.vcloud.abrmodule.ISegmentItem
                        public final long getTimestamp() {
                            Method method;
                            Long l = this.LJ;
                            if (l != null) {
                                return l.longValue();
                            }
                            long jLongValue = -1;
                            if (this.LIZIZ && (method = LJIIJJI) != null) {
                                try {
                                    Long l2 = (Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZ, new Object[0]);
                                    this.LJ = l2;
                                    jLongValue = l2.longValue();
                                    return jLongValue;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.tt.abr.seg", "gtim3", "java/lang/Exception", ProfileManager.VERSION);
                                    this.LJ = Long.valueOf(jLongValue);
                                }
                            }
                            return jLongValue;
                        }

                        {
                            this.LIZ = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                            if (LJIIIIZZ == null) {
                                if (!LJII) {
                                    try {
                                        Class<?> clsLJIIJ = TTHelper.LJIIJ(CameraPositionSearchWaitTime.DEFAULT, "com.ss.ttm.player.SidxListObject$SidxItem");
                                        LJIIIIZZ = clsLJIIJ;
                                        LJIIIZ = clsLJIIJ.getMethod("getIndex", new Class[0]);
                                        LJIIJ = LJIIIIZZ.getMethod("getOffset", new Class[0]);
                                        LJIIJJI = LJIIIIZZ.getMethod("getTimestamp", new Class[0]);
                                        LJIIL = LJIIIIZZ.getMethod("getDuration", new Class[0]);
                                        LJIILIIL = LJIIIIZZ.getMethod("getSize", new Class[0]);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.tt.abr.seg", "<i", "java/lang/Exception", ProfileManager.VERSION);
                                        this.LIZ = null;
                                        LJII = true;
                                    }
                                } else {
                                    this.LIZ = null;
                                }
                            }
                            Object obj = this.LIZ;
                            if (obj != null && obj.getClass().equals(LJIIIIZZ)) {
                                this.LIZIZ = true;
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.abr.SegmentInfo", "getItems", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    public C0H4K(Object obj) {
        this.LIZ = obj;
        if (LJIIIZ == null) {
            if (!LJIIIIZZ) {
                try {
                    Class<?> clsLJIIJ = TTHelper.LJIIJ(CameraPositionSearchWaitTime.DEFAULT, "com.ss.ttm.player.SidxListObject");
                    LJIIIZ = clsLJIIJ;
                    LJIIJ = clsLJIIJ.getMethod("getMediaType", new Class[0]);
                    LJIIJJI = LJIIIZ.getMethod("getTotalNum", new Class[0]);
                    LJIIL = LJIIIZ.getMethod("getStartIndex", new Class[0]);
                    LJIILIIL = LJIIIZ.getMethod("getEndIndex", new Class[0]);
                    LJIILJJIL = LJIIIZ.getMethod("getBitrate", new Class[0]);
                    LJIILL = LJIIIZ.getMethod("getFileId", new Class[0]);
                    LJIILLIIL = LJIIIZ.getMethod("getItem", Integer.TYPE);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.abr.SegmentInfo", "<i", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZ = null;
                    LJIIIIZZ = true;
                }
            } else {
                this.LIZ = null;
            }
        }
        Object obj2 = this.LIZ;
        if (obj2 != null && obj2.getClass().equals(LJIIIZ)) {
            this.LIZIZ = true;
        }
    }
}
