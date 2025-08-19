package com.byted.dlna.source.runnable;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint;
import com.byted.dlna.source.api.IDLNABrowseListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class StartBrowserRunnable implements Runnable {
    public static final String TAG = "StartBrowserRunnable";
    public CallbackRunnable _d_p;
    public IDLNABrowseListener browseListener;
    public ControlPoint controlPoint;
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public TeaEventTrack mTeaEventTrack;

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        this.mLogger.i(TAG, "_DLNA_SEARCH run");
        ControlPoint controlPoint = this.controlPoint;
        boolean zStart = false;
        if (controlPoint != null) {
            try {
                zStart = controlPoint.start();
                this.controlPoint.search();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (zStart) {
                return;
            }
        } else {
            this.mMonitor.getSourceMonitor().sendDlnaBrowseError(22900010, " StartBrowserRunnable control point is null", null);
            if (this.mTeaEventTrack != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put("err_code", String.valueOf(22900010));
                map.put("err_msg", "StartBrowserRunnable control point is null");
                map.put("err_exception", "");
                this.mTeaEventTrack.trackDlnaBrowse("failure", map);
            }
            IDLNABrowseListener iDLNABrowseListener = this.browseListener;
            if (iDLNABrowseListener != null) {
                iDLNABrowseListener.onError(22100002, "dlna start control class is null");
                return;
            }
        }
        IDLNABrowseListener iDLNABrowseListener2 = this.browseListener;
        if (iDLNABrowseListener2 != null) {
            iDLNABrowseListener2.onError(22100001, "dlna start server failed");
        }
    }

    public StartBrowserRunnable(ContextManager.CastContext castContext, ControlPoint controlPoint, IDLNABrowseListener iDLNABrowseListener) {
        this.controlPoint = controlPoint;
        this.mCastContext = castContext;
        this.browseListener = iDLNABrowseListener;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
    }
}
