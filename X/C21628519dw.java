package X;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.controller.refactor.base.MaxSizeAndSafeGetNullMap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.BufferTimeReport;
import com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationMobHelper;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.19dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21628519dw extends C21621919cs {
    public boolean LIZLLL;
    public boolean LJ;
    public final C19890712lK LJFF;
    public final C20129613il LJI;
    public C1167420gNN LJII;
    public final Map<String, Long> LJIIIIZZ;
    public final MaxSizeAndSafeGetNullMap LJIIIZ;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x05fc  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0a18  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0aba  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0ad5  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0ae6  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0afc  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0b10  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0b35  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0b42  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0b4f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0b6d  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0b7d  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0b8e  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0b9d  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0baa  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0be1 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0bee  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0bfb  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0c25  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0c48  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0c51  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0c7a  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0c9e  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0ca2  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0ca6  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0cab  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0cc1  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0cca  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0cfc  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0d4b  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0d6a  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0df4  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x0e42  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0e5b  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0e7d  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0e9f  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0eb8  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0ec8  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0ed1  */
    /* JADX WARN: Removed duplicated region for block: B:479:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x002d A[Catch: JSONException -> 0x01f4, TRY_ENTER, TryCatch #1 {JSONException -> 0x01f4, blocks: (B:5:0x002d, B:9:0x003a, B:11:0x0040, B:12:0x0043, B:13:0x0048, B:6:0x0031, B:8:0x0037), top: B:461:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIZILJ(com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel r43, com.ss.android.ugc.aweme.feed.model.Aweme r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, long r48, X.C1693350u3e r50, java.lang.String r51, java.lang.String r52, java.lang.String r53, long r54, long r56, double r58, java.lang.String r60, java.lang.String r61, java.lang.String r62, java.lang.String r63, android.app.Activity r64, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r65, com.ss.android.ugc.aweme.search.mob.ItemMobParam r66, java.lang.String r67) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21628519dw.LJIIZILJ(com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, java.lang.String, long, X.0u3e, java.lang.String, java.lang.String, java.lang.String, long, long, double, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.app.Activity, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder, com.ss.android.ugc.aweme.search.mob.ItemMobParam, java.lang.String):void");
    }

    public final C1167420gNN LJIILL() {
        C1167420gNN c1167420gNN = this.LJII;
        if (c1167420gNN != null) {
            return c1167420gNN;
        }
        FragmentActivity activity = this.LIZIZ.getFragment().getActivity();
        if (activity != null) {
            this.LJII = (C1167420gNN) ViewModelProviders.of(activity).get(C1167420gNN.class);
        }
        return this.LJII;
    }

    public static boolean LJIILLIIL(String str) {
        if (!"related_video_page".equalsIgnoreCase(str) && !"related_video_page".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final long LJIILJJIL(String str) {
        if (!TextUtils.isEmpty(str) && ((HashMap) this.LJIIIIZZ).containsKey(str)) {
            return ((Long) ((HashMap) this.LJIIIIZZ).get(str)).longValue();
        }
        return -1L;
    }

    public static void LJIILIIL(VideoPlayTimeEvent videoPlayTimeEvent, Aweme aweme) {
        videoPlayTimeEvent.LIZLLL("is_title_fold", String.valueOf(aweme.getIsTitleFold()));
    }

    public final void LJIJ(long j, String str) {
        if (LJIILL() != null) {
            LJIILL().al1(j, str);
        }
        if (!TextUtils.isEmpty(str)) {
            if (j >= 0) {
                ((HashMap) this.LJIIIIZZ).put(str, Long.valueOf(j));
            } else {
                ((HashMap) this.LJIIIIZZ).remove(str);
            }
        }
        if (j != -1) {
            SubtitleAndTranslationMobHelper.LIZJ(j, str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13il] */
    public C21628519dw(C19891112lO c19891112lO, C19890712lK c19890712lK, IBaseListFragmentPanel iBaseListFragmentPanel) {
        super(c19891112lO, iBaseListFragmentPanel);
        this.LJI = new Object() { // from class: X.13il
            static {
                Lazy lazy = BufferTimeReport.LIZ;
                if (((Boolean) BufferTimeReport.LIZ.getValue()).booleanValue()) {
                    C20091713ce c20091713ce = C20091713ce.LJIJI;
                    c20091713ce.LIZ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13id
                        @Override // X.InterfaceC791210Uu4
                        public final void accept(Object obj) {
                            String str = ((C20058513To) obj).LIZIZ;
                            if (!TextUtils.isEmpty(str)) {
                                TypeIntrinsics.asMutableMap(VideoBlockInfoCollector.LIZLLL).remove(str);
                                TypeIntrinsics.asMutableMap(VideoBlockInfoCollector.LIZ).remove(str);
                            }
                        }
                    });
                    c20091713ce.LIZJ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13ik
                        @Override // X.InterfaceC791210Uu4
                        public final void accept(Object obj) {
                            String str = ((C20057313Tc) obj).LIZIZ;
                            if (!TextUtils.isEmpty(str)) {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                if (str != null && jElapsedRealtime > 0) {
                                    VideoBlockInfoCollector.LIZ.put(str, Long.valueOf(jElapsedRealtime));
                                }
                            }
                        }
                    });
                    c20091713ce.LJIIJ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13im
                        /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
                        @Override // X.InterfaceC791210Uu4
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void accept(java.lang.Object r11) {
                            /*
                                r10 = this;
                                X.13b2 r11 = (X.C20081713b2) r11
                                java.lang.String r7 = r11.LIZIZ
                                boolean r1 = r11.LIZJ
                                boolean r0 = android.text.TextUtils.isEmpty(r7)
                                if (r0 != 0) goto L23
                                long r5 = android.os.SystemClock.elapsedRealtime()
                                if (r1 == 0) goto L24
                                if (r7 == 0) goto L20
                                com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap<java.lang.String, com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector$BlockType> r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LJ
                                r0.remove(r7)
                                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                                com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap<java.lang.String, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZIZ
                                r0.put(r7, r1)
                            L20:
                                com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZLLL(r7, r5)
                            L23:
                                return
                            L24:
                                boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZIZ(r7)
                                if (r0 == 0) goto L23
                                if (r7 == 0) goto L33
                                java.lang.Boolean r1 = java.lang.Boolean.FALSE
                                com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap<java.lang.String, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZIZ
                                r0.put(r7, r1)
                            L33:
                                r8 = 0
                                if (r7 == 0) goto L8f
                                com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap<java.lang.String, java.lang.Long> r1 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZJ
                                boolean r0 = r1.containsKey(r7)
                                if (r0 == 0) goto L8f
                                java.lang.Object r0 = r1.get(r7)
                                java.lang.Long r0 = (java.lang.Long) r0
                                if (r0 == 0) goto L8f
                                long r3 = r0.longValue()
                            L4b:
                                com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector$BlockType r1 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZ(r3, r5, r7)
                                com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector$BlockType r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.BlockType.INVALID
                                if (r0 == r1) goto L23
                                com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector$BlockType r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.BlockType.PRE_BLOCK
                                if (r1 != r0) goto L5b
                                long r3 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZJ(r7)
                            L5b:
                                int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                                if (r0 <= 0) goto L23
                                if (r7 == 0) goto L23
                                com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap<java.lang.String, com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector$BlockType> r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LJ
                                r0.remove(r7)
                                int r0 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                                if (r0 <= 0) goto L23
                                int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                                if (r0 <= 0) goto L23
                                com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap<java.lang.String, java.util.concurrent.ConcurrentLinkedDeque<java.lang.Long>> r2 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZLLL
                                boolean r0 = r2.containsKey(r7)
                                if (r0 == 0) goto L7e
                                java.lang.Object r1 = r2.get(r7)
                                java.util.concurrent.ConcurrentLinkedDeque r1 = (java.util.concurrent.ConcurrentLinkedDeque) r1
                                if (r1 != 0) goto L86
                            L7e:
                                java.util.concurrent.ConcurrentLinkedDeque r1 = new java.util.concurrent.ConcurrentLinkedDeque
                                r1.<init>()
                                r2.put(r7, r1)
                            L86:
                                long r5 = r5 - r3
                                java.lang.Long r0 = java.lang.Long.valueOf(r5)
                                r1.add(r0)
                                return
                            L8f:
                                r3 = 0
                                goto L4b
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C20129713im.accept(java.lang.Object):void");
                        }
                    });
                    c20091713ce.LIZLLL.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13io
                        @Override // X.InterfaceC791210Uu4
                        public final void accept(Object obj) {
                            String str = ((C20057113Ta) obj).LIZIZ;
                            if (!TextUtils.isEmpty(str)) {
                                boolean zLIZIZ = VideoBlockInfoCollector.LIZIZ(str);
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                if (zLIZIZ && VideoBlockInfoCollector.LIZJ.containsKey(str)) {
                                    VideoBlockInfoCollector.LIZLLL(str, jElapsedRealtime);
                                }
                            }
                        }
                    });
                    c20091713ce.LJ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13in
                        /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
                        @Override // X.InterfaceC791210Uu4
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void accept(java.lang.Object r9) {
                            /*
                                r8 = this;
                                X.13bB r9 = (X.C20082613bB) r9
                                java.lang.String r7 = r9.LIZIZ
                                boolean r0 = android.text.TextUtils.isEmpty(r7)
                                if (r0 != 0) goto L5b
                                long r1 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZJ(r7)
                                r3 = 0
                                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                                if (r0 <= 0) goto L5f
                                r0 = 1
                            L15:
                                long r5 = android.os.SystemClock.elapsedRealtime()
                                if (r0 == 0) goto L5b
                                boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZIZ(r7)
                                if (r0 == 0) goto L5b
                                if (r7 == 0) goto L5c
                                com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap<java.lang.String, java.lang.Long> r1 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZJ
                                boolean r0 = r1.containsKey(r7)
                                if (r0 == 0) goto L5c
                                java.lang.Object r0 = r1.get(r7)
                                java.lang.Long r0 = (java.lang.Long) r0
                                if (r0 == 0) goto L5c
                                long r1 = r0.longValue()
                            L37:
                                com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector$BlockType r6 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZ(r1, r5, r7)
                                com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector$BlockType r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.BlockType.INVALID
                                if (r0 == r6) goto L5b
                                if (r7 == 0) goto L4c
                                com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap<java.lang.String, com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector$BlockType> r5 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LJ
                                boolean r0 = r5.containsKey(r7)
                                if (r0 != 0) goto L4c
                                r5.put(r7, r6)
                            L4c:
                                com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector$BlockType r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.BlockType.PRE_BLOCK
                                if (r6 != r0) goto L54
                                long r1 = com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZJ(r7)
                            L54:
                                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                                if (r0 <= 0) goto L5b
                                com.ss.android.ugc.aweme.feed.plato.business.experience.accuracy.VideoBlockInfoCollector.LIZLLL(r7, r3)
                            L5b:
                                return
                            L5c:
                                r1 = 0
                                goto L37
                            L5f:
                                r0 = 0
                                goto L15
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C20129813in.accept(java.lang.Object):void");
                        }
                    });
                }
            }
        };
        this.LJIIIZ = new MaxSizeAndSafeGetNullMap(100, new InterfaceC1144304Sw() { // from class: X.19e1
            @Override // X.InterfaceC1144304Sw
            public final Object get() {
                return new ArrayList();
            }
        });
        this.LJFF = c19890712lK;
        this.LJIIIIZZ = new HashMap();
    }
}
