package com.amap.api.mapcore2d;

import X.C0XNL;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.amap.api.maps2d.CameraUpdate;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes41.dex */
public class ce extends LinearLayout {
    public Bitmap a;
    public Bitmap b;
    public Bitmap c;
    public Bitmap d;
    public Bitmap e;
    public Bitmap f;
    public ImageView g;
    public ImageView h;
    public aq i;
    public y j;
    public int k;

    public boolean com_amap_api_mapcore2d_ce__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_amap_api_mapcore2d_ce_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int b() {
        return this.k;
    }

    public void a() {
        try {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = this.b;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            Bitmap bitmap3 = this.c;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            Bitmap bitmap4 = this.d;
            if (bitmap4 != null) {
                bitmap4.recycle();
            }
            Bitmap bitmap5 = this.e;
            if (bitmap5 != null) {
                bitmap5.recycle();
            }
            Bitmap bitmap6 = this.f;
            if (bitmap6 != null) {
                bitmap6.recycle();
            }
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
        } catch (Exception e) {
            cm.a(e, "ZoomControllerView", "destory");
        }
    }

    public void a(int i) {
        this.k = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.g);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.h);
        addView(this.g);
        addView(this.h);
    }

    public void a(float f) {
        try {
            if (f < this.j.getMaxZoomLevel() && f > this.j.getMinZoomLevel()) {
                this.g.setImageBitmap(this.a);
                this.h.setImageBitmap(this.c);
            } else if (f <= this.j.getMinZoomLevel()) {
                this.h.setImageBitmap(this.d);
                this.g.setImageBitmap(this.a);
            } else if (f >= this.j.getMaxZoomLevel()) {
                this.g.setImageBitmap(this.b);
                this.h.setImageBitmap(this.c);
            }
        } catch (Throwable th) {
            cm.a(th, "ZoomControllerView", "setZoomBitmap");
        }
    }

    public static boolean com_amap_api_mapcore2d_ce_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ce ceVar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(ceVar.com_amap_api_mapcore2d_ce__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, ceVar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ce(Context context, aq aqVar, y yVar) {
        super(context);
        setWillNotDraw(false);
        this.i = aqVar;
        this.j = yVar;
        try {
            this.a = cm.a("zoomin_selected2d.png");
            this.a = cm.a(this.a, q.a);
            this.b = cm.a("zoomin_unselected2d.png");
            this.b = cm.a(this.b, q.a);
            this.c = cm.a("zoomout_selected2d.png");
            this.c = cm.a(this.c, q.a);
            this.d = cm.a("zoomout_unselected2d.png");
            this.d = cm.a(this.d, q.a);
            this.e = cm.a("zoomin_pressed2d.png");
            this.f = cm.a("zoomout_pressed2d.png");
            this.e = cm.a(this.e, q.a);
            this.f = cm.a(this.f, q.a);
            ImageView imageView = new ImageView(context);
            this.g = imageView;
            imageView.setImageBitmap(this.a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new View.OnClickListener() { // from class: com.amap.api.mapcore2d.ce.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_amap_api_mapcore2d_ce$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_amap_api_mapcore2d_ce$1__onClick$___twin___(View view) {
                    ce.this.h.setImageBitmap(ce.this.c);
                    if (ce.this.j.getZoomLevel() > ((int) ce.this.j.getMaxZoomLevel()) - 2) {
                        ce.this.g.setImageBitmap(ce.this.b);
                    } else {
                        ce.this.g.setImageBitmap(ce.this.a);
                    }
                    ce ceVar = ce.this;
                    ceVar.a(ceVar.j.getZoomLevel() + 1.0f);
                    ce.this.i.c();
                }

                public static void com_amap_api_mapcore2d_ce$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_amap_api_mapcore2d_ce$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_amap_api_mapcore2d_ce$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_amap_api_mapcore2d_ce$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_amap_api_mapcore2d_ce$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                        }
                    } catch (Exception unused) {
                    }
                }
            });
            ImageView imageView2 = new ImageView(context);
            this.h = imageView2;
            imageView2.setImageBitmap(this.c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new View.OnClickListener() { // from class: com.amap.api.mapcore2d.ce.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_amap_api_mapcore2d_ce$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_amap_api_mapcore2d_ce$2__onClick$___twin___(View view) {
                    ce.this.g.setImageBitmap(ce.this.a);
                    ce ceVar = ce.this;
                    ceVar.a(ceVar.j.getZoomLevel() - 1.0f);
                    if (ce.this.j.getZoomLevel() < ((int) ce.this.j.getMinZoomLevel()) + 2) {
                        ce.this.h.setImageBitmap(ce.this.d);
                    } else {
                        ce.this.h.setImageBitmap(ce.this.c);
                    }
                    ce.this.i.d();
                }

                public static void com_amap_api_mapcore2d_ce$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_amap_api_mapcore2d_ce$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                        com_amap_api_mapcore2d_ce$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                    }
                }

                public static void com_amap_api_mapcore2d_ce$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    anonymousClass2.com_amap_api_mapcore2d_ce$2__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
                        }
                    } catch (Exception unused) {
                    }
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.g, new View.OnTouchListener() { // from class: com.amap.api.mapcore2d.ce.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (ce.this.j.getZoomLevel() >= ce.this.j.getMaxZoomLevel()) {
                        return false;
                    }
                    if (motionEvent.getAction() == 0) {
                        ce.this.g.setImageBitmap(ce.this.e);
                    } else if (motionEvent.getAction() == 1) {
                        ce.this.g.setImageBitmap(ce.this.a);
                        try {
                            ce.this.j.animateCamera(new CameraUpdate(m.b()));
                            return false;
                        } catch (RemoteException e) {
                            cm.a(e, "ZoomControllerView", "ontouch");
                            return false;
                        }
                    }
                    return false;
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.h, new View.OnTouchListener() { // from class: com.amap.api.mapcore2d.ce.4
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (ce.this.j.getZoomLevel() <= ce.this.j.getMinZoomLevel()) {
                        return false;
                    }
                    if (motionEvent.getAction() == 0) {
                        ce.this.h.setImageBitmap(ce.this.f);
                    } else if (motionEvent.getAction() == 1) {
                        ce.this.h.setImageBitmap(ce.this.c);
                        try {
                            ce.this.j.animateCamera(new CameraUpdate(m.c()));
                            return false;
                        } catch (RemoteException e) {
                            cm.a(e, "ZoomControllerView", "onTouch");
                            return false;
                        }
                    }
                    return false;
                }
            });
            this.g.setPadding(0, 0, 20, -2);
            this.h.setPadding(0, 0, 20, 20);
            setOrientation(1);
            addView(this.g);
            addView(this.h);
        } catch (Throwable th) {
            cm.a(th, "ZoomControllerView", "ZoomControllerView");
        }
    }
}
